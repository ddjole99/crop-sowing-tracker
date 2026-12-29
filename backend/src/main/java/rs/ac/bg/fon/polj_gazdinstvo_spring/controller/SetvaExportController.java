package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import rs.ac.bg.fon.polj_gazdinstvo_spring.service.SetvaExportService;

@RestController
@RequestMapping("/api/setve/export")
@CrossOrigin
public class SetvaExportController {

  private final SetvaExportService exportService;

  public SetvaExportController(SetvaExportService exportService) {
    this.exportService = exportService;
  }

  @PreAuthorize("hasAuthority('READ')")
  @GetMapping("/xlsx")
  public ResponseEntity<byte[]> exportXlsx() throws Exception {
    byte[] data = exportService.exportXlsx();
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=setve.xlsx")
      .contentType(MediaType.parseMediaType(
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
      ))
      .body(data);
  }

  @PreAuthorize("hasAuthority('READ')")
  @GetMapping("/pdf")
  public ResponseEntity<byte[]> exportPdf() throws Exception {
    byte[] data = exportService.exportPdf();
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=setve.pdf")
      .contentType(MediaType.APPLICATION_PDF)
      .body(data);
  }
}
