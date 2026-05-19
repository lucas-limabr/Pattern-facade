package com.designPattern.facade.core;

import java.io.File;

public class VideoFacade {

    public static boolean uploadVideo(File file, String destination) {
        if (!VideoValidator.getInstance().validateVideo(file)) {
            return false;
        }
        file = VideoConverter.getInstance().convertVideo(file);
        file = VideoCompressor.getInstance().compressorVideo(file);

        return VideoStorageService.getInstance().storeVideo(file, destination);
    }
}
