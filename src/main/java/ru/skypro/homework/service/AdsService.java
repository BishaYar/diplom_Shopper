package ru.skypro.homework.service;

import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.AdCreateUpdate;
import ru.skypro.homework.dto.AdExtended;
import ru.skypro.homework.dto.Ads;

public interface AdsService {
    Ads getAllAds();

    Ad addAd(AdCreateUpdate properties, String imagePath, String authorEmail);

    AdExtended getAd(Integer id);

    void removeAd(Integer id, String authorEmail);

    Ad updateAd(Integer id, AdCreateUpdate updateAd, String authorEmail);

    Ads getAdsMe(String authorEmail);

    Ad updateImage(Integer id, String imagePath, String authorEmail);

    boolean isAdOwner(Integer id, String email);
}
