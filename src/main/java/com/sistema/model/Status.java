package com.sistema.model;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public enum Status {
    Jogando,
    Pausado,
    Completado,
    Abandonado,
    Wishlist,
    Backlog
}
