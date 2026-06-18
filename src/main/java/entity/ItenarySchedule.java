/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author TUF
 */
@Entity
@Table(name = "itenary_schedule")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ItenarySchedule.findAll", query = "SELECT i FROM ItenarySchedule i"),
    @NamedQuery(name = "ItenarySchedule.findByTransportId", query = "SELECT i FROM ItenarySchedule i WHERE i.transportId = :transportId"),
    @NamedQuery(name = "ItenarySchedule.findByDay", query = "SELECT i FROM ItenarySchedule i WHERE i.day = :day")})
public class ItenarySchedule implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "TransportId")
    private Integer transportId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Day")
    private int day;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 16777215)
    @Column(name = "Details")
    private String details;
    @JoinColumn(name = "PackageId", referencedColumnName = "packageId")
    @ManyToOne(optional = false)
    private Packages packageId;

    public ItenarySchedule() {
    }

    public ItenarySchedule(Integer transportId) {
        this.transportId = transportId;
    }

    public ItenarySchedule(Integer transportId, int day, String details) {
        this.transportId = transportId;
        this.day = day;
        this.details = details;
    }

    public Integer getTransportId() {
        return transportId;
    }

    public void setTransportId(Integer transportId) {
        this.transportId = transportId;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Packages getPackageId() {
        return packageId;
    }

    public void setPackageId(Packages packageId) {
        this.packageId = packageId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (transportId != null ? transportId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ItenarySchedule)) {
            return false;
        }
        ItenarySchedule other = (ItenarySchedule) object;
        if ((this.transportId == null && other.transportId != null) || (this.transportId != null && !this.transportId.equals(other.transportId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.ItenarySchedule[ transportId=" + transportId + " ]";
    }
    
}
