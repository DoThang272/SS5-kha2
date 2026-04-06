package re.edu.enity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

//@Entity(name = "Ins")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100)
    private String name;
    @Column(unique = true)
    private String email;

//    @OneToMany(mappedBy = "isntructors", fetch = FetchType.EAGER)
//    private List<Courses> courses;

}
