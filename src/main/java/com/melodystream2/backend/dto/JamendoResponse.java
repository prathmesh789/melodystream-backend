package com.melodystream2.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class JamendoResponse {
    private List<JamendoTrack> results;
}