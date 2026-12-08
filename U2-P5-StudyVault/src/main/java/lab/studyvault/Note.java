package lab.studyvault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/**
 * Una nota guardada en la boveda.
 *
 * DATOS SENSIBLES: ownerPhone (dato personal) y body (contenido privado de la
 * nota) se guardan TAL CUAL en la base de datos. Cualquiera con acceso a la base,
 * a un respaldo o a un volcado los lee en claro.
 */
@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String ownerName;

    /** Dato personal. Se guarda en claro. */
    private String ownerPhone;

    /** Contenido privado de la nota. Se guarda en claro. */
    @Column(length = 4000)
    private String body;

    private LocalDateTime createdAt;

    protected Note() {
    }

    public Note(String title, String ownerName, String ownerPhone, String body) {
        this.title = title;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.body = body;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getOwnerName() { return ownerName; }
    public String getOwnerPhone() { return ownerPhone; }
    public String getBody() { return body; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    /** Incluye TODOS los campos, incluidos los sensibles. Se usa en los logs. */
    @Override
    public String toString() {
        return "Note{id=" + id + ", title='" + title + "', ownerName='" + ownerName
                + "', ownerPhone='" + ownerPhone + "', body='" + body + "'}";
    }
}
