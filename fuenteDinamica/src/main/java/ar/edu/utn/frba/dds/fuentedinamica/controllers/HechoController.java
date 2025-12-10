package ar.edu.utn.frba.dds.fuentedinamica.controllers;

import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.services.IHechoService;
import ar.edu.utn.frba.dds.fuentedinamica.services.ISolicitudDeModificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fuenteDinamica")
@CrossOrigin(origins = {"http://localhost:8081", "http://localhost:8085"})
public class HechoController {
  @Autowired
  private IHechoService hechoService;

  @Autowired
  private ISolicitudDeModificacionService solicitudService;

  @GetMapping("/hechos")
  public List<HechoOutputDTO> conseguirTodosLosHechosDeFuente(@RequestParam(required = false) LocalDateTime fechaAlta,
                                                              @RequestParam(required = false) Boolean enRevision,
                                                              @ModelAttribute FiltroDto filtros) {
    List<HechoOutputDTO> hechos = new ArrayList<>();
    if (fechaAlta == null && enRevision == null) {
      hechos = this.hechoService.obtenerHechosPorFiltros(filtros);
    } else if (fechaAlta != null) {
      hechos = this.hechoService.obtenerLosHechosDesde(fechaAlta);
    } else if (enRevision != null) {
      hechos = this.solicitudService.obtenerHechos();
    }
    return hechos;
  }

  @GetMapping("/hechos/{hechoId}")
  public HechoOutputDTO conseguirHechoPorId(@PathVariable String hechoId) {
    return this.hechoService.obtenerHechoPorId(hechoId);
  }

  @PatchMapping("/hechos/{hechoId}")
  public HechoOutputDTO eliminarHecho(@PathVariable String hechoId, @RequestBody Map<String, Object> body) {
    Boolean estaEliminado = (Boolean) body.get("estaEliminado");
    return this.hechoService.eliminarHecho(hechoId, estaEliminado);
  }

  @PostMapping("/hechos")
  public HechoOutputDTO crearHecho(@RequestBody HechoInputDTO hecho) {
    return this.hechoService.crearHecho(hecho);
  }

  @PostMapping("/multimedia")
  public ContenidoMultimediaDto subirMultimedia(@RequestParam("archivo") MultipartFile archivo) {
    return this.hechoService.subirContenidoMultimedia(archivo);
  }

  @GetMapping("/multimedia/hechos/{archivo}")
  public ResponseEntity<Resource> verMultimedia(@PathVariable("archivo") String archivo) {
    try {
      Path uploadDir = Paths.get("uploads/multimedia/hechos").toAbsolutePath().normalize();
      Path filePath = uploadDir.resolve(archivo).normalize();
      Resource resource = new UrlResource(filePath.toUri());
      if (!resource.exists() || !resource.isReadable()) {
        return ResponseEntity.notFound().build();
      }

      String contentType = Files.probeContentType(filePath);
      if (contentType == null) {
        contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
      }

      return ResponseEntity.ok()
          .contentType(MediaType.parseMediaType(contentType))
          .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + resource.getFilename())
          .body(resource);
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }

}
