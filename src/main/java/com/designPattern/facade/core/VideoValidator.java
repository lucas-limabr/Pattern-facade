package com.designPattern.facade.core;

import java.io.File;

public class VideoValidator {

    private static VideoValidator videoValidator = new VideoValidator();

    private VideoValidator() {}

    public static VideoValidator getInstance() {
        return videoValidator;
    };

    public boolean validateVideo(File file) {
        return file.getPath().endsWith(".mp4") || file.getPath().endsWith(".avi") || file.getPath().endsWith(".mkv");
    }
}
