package com.demo.springdemo.Service;

import com.demo.springdemo.Model.Artist;
import org.springframework.stereotype.Service;

@Service
public class ArtistService {
    public Artist getFavoriteArtist(){
        return new Artist(
                "TobyMac",
                "Speak Life",
                "Speak Life"
        );
    }
}
