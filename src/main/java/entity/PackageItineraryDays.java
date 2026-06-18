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
@Table(name = "package_itinerary_days")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PackageItineraryDays.findAll", query = "SELECT p FROM PackageItineraryDays p"),
    @NamedQuery(name = "PackageItineraryDays.findByItinerarydayid", query = "SELECT p FROM PackageItineraryDays p WHERE p.itinerarydayid = :itinerarydayid"),
    @NamedQuery(name = "PackageItineraryDays.findByDayNumber", query = "SELECT p FROM PackageItineraryDays p WHERE p.dayNumber = :dayNumber"),
    @NamedQuery(name = "PackageItineraryDays.findByTitle", query = "SELECT p FROM PackageItineraryDays p WHERE p.title = :title"),
    @NamedQuery(name = "PackageItineraryDays.findByHasNightStay", query = "SELECT p FROM PackageItineraryDays p WHERE p.hasNightStay = :hasNightStay")})
public class PackageItineraryDays implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Itinerary_day_id")
    private Integer itinerarydayid;
    @Basic(optional = false)
    @NotNull
    @Column(name = "day_number")
    private int dayNumber;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2000)
    @Column(name = "Title")
    private String title;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Description")
    private String description;
    @Basic(optional = false)
    @NotNull
    @Column(name = "has_night_stay")
    private int hasNightStay;
    @JoinColumn(name = "PackageId", referencedColumnName = "packageId")
    @ManyToOne(optional = false)
    private Packages packageId;
    @JoinColumn(name = "LocationId", referencedColumnName = "LocationId")
    @ManyToOne(optional = false)
    private Location locationId;

    public PackageItineraryDays() {
    }

    public PackageItineraryDays(Integer itinerarydayid) {
        this.itinerarydayid = itinerarydayid;
    }

    public PackageItineraryDays(Integer itinerarydayid, int dayNumber, String title, String description, int hasNightStay) {
        this.itinerarydayid = itinerarydayid;
        this.dayNumber = dayNumber;
        this.title = title;
        this.description = description;
        this.hasNightStay = hasNightStay;
    }

    public Integer getItinerarydayid() {
        return itinerarydayid;
    }

    public void setItinerarydayid(Integer itinerarydayid) {
        this.itinerarydayid = itinerarydayid;
    }

    public int getDayNumber() {
        return dayNumber;
    }

    public void setDayNumber(int dayNumber) {
        this.dayNumber = dayNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getHasNightStay() {
        return hasNightStay;
    }

    public void setHasNightStay(int hasNightStay) {
        this.hasNightStay = hasNightStay;
    }

    public Packages getPackageId() {
        return packageId;
    }

    public void setPackageId(Packages packageId) {
        this.packageId = packageId;
    }

    public Location getLocationId() {
        return locationId;
    }

    public void setLocationId(Location locationId) {
        this.locationId = locationId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (itinerarydayid != null ? itinerarydayid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PackageItineraryDays)) {
            return false;
        }
        PackageItineraryDays other = (PackageItineraryDays) object;
        if ((this.itinerarydayid == null && other.itinerarydayid != null) || (this.itinerarydayid != null && !this.itinerarydayid.equals(other.itinerarydayid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.PackageItineraryDays[ itinerarydayid=" + itinerarydayid + " ]";
    }
    
}
