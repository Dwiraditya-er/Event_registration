package com.example.eventreg.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String namaEvent;
    private String lokasi;
    private LocalDate tanggal;
    private String deskripsi;

    // Relasi: Jika Event dihapus, peserta di dalamnya juga terhapus (Cascade)
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participant> participants;
}