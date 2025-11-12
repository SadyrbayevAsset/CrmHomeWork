package kz.Asset.CRM.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "applications")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "username",length = 200)
    private String userName;
    @JoinColumn(name="course_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Course course;
    @Column(name="commentary",length = 1000)
    private String commentary;
    @Column(name="phone",length = 15)
    private String phone;
    @Column(name="handled")
    private boolean handled;

}
