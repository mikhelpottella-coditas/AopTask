package com.task.aoptask.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.bytecode.enhance.spi.EnhancementInfo;

@Entity
@Getter @Setter
public class Administrator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true,nullable = false)
    private User user;

}
