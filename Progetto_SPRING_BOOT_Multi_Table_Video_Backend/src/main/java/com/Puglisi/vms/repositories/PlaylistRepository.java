package com.Puglisi.vms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Puglisi.vms.models.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {

}
