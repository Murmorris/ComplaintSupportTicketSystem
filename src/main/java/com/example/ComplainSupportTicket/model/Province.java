package com.example.ComplainSupportTicket.model;



import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "provinces")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Province {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long provinceId;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private Integer code;

    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
    @Builder.Default
    private Set<District> districts = new HashSet<>();

    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
    @Builder.Default
    private Set<Location> locations = new HashSet<>();
}
