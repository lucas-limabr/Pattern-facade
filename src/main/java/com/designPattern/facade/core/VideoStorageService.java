package com.designPattern.facade.core;

import java.io.File;

public class VideoStorageService {

    private static final VideoStorageService videoStorageService = new VideoStorageService();

    private VideoStorageService() {
    }

    public static VideoStorageService getInstance() {
        return videoStorageService;
    }

    public boolean storeVideo(File file, String destination) {
        return file.exists() && !destination.isEmpty();
    }
}
