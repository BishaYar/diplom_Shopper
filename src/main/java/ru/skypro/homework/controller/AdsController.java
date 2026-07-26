package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.AdCreateUpdate;
import ru.skypro.homework.dto.AdExtended;
import ru.skypro.homework.dto.Ads;

import java.io.IOException;

@RestController
@RequestMapping("/ads")
@Tag(name = "Объявления", description = "Управление объявлениями")
public class AdsController {

    @Operation(summary = "Получение всех объявлений", description = "Возвращает список всех объявлений")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = Ads.class)))
    @GetMapping
    public ResponseEntity<Ads> getAllAds() {
        return (ResponseEntity<Ads>) ResponseEntity.ok();//adsService.getAllAds());
    }

    @Operation(summary = "Добавление объявления", description = "Создает новое объявление")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(implementation = Ad.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Ad> addAd(
            @RequestPart("properties") AdCreateUpdate properties,
            @RequestPart("image") MultipartFile image,
            Authentication authentication) throws IOException {
        return (ResponseEntity<Ad>) ResponseEntity.ok();//ResponseEntity.status(201).body(ad);
    }

    @Operation(summary = "Получение информации об объявлении", description = "Возвращает расширенную информацию об объявлении")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdExtended.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "404", description = "Not found")
    @GetMapping("/{id}")
    public ResponseEntity<AdExtended> getAds(@PathVariable Integer id) {
        return (ResponseEntity<AdExtended>) ResponseEntity.ok();//(adsService.getAd(id));
    }

    @Operation(summary = "Удаление объявления", description = "Удаляет объявление по id")
    @ApiResponse(responseCode = "204", description = "No Content")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeAd(@PathVariable Integer id,
                                      Authentication authentication) {
         return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Обновление информации об объявлении", description = "Обновляет данные объявления")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = Ad.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Not found")
    @PatchMapping("/{id}")
    public ResponseEntity<Ad> updateAds(
            @PathVariable Integer id,
            @RequestBody AdCreateUpdate updateAd,
            Authentication authentication) {
        return (ResponseEntity<Ad>) ResponseEntity.ok();
    }

    @Operation(summary = "Получение объявлений авторизованного пользователя", description = "Возвращает объявления текущего пользователя")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = Ads.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @GetMapping("/me")
    public ResponseEntity<Ads> getAdsMe(Authentication authentication) {
        return (ResponseEntity<Ads>) ResponseEntity.ok();
    }

    @Operation(summary = "Обновление картинки объявления", description = "Обновляет изображение объявления")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = Ad.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Not found")
    @PatchMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Ad> updateImage(
            @PathVariable Integer id,
            @RequestParam MultipartFile image,
            Authentication authentication) throws IOException {

        return (ResponseEntity<Ad>) ResponseEntity.ok();
    }
}
