/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author TUF
 */
@Entity
@Table(name = "room_types")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RoomTypes.findAll", query = "SELECT r FROM RoomTypes r"),
    @NamedQuery(name = "RoomTypes.findByRoomtypeId", query = "SELECT r FROM RoomTypes r WHERE r.roomtypeId = :roomtypeId"),
    @NamedQuery(name = "RoomTypes.findByTypeName", query = "SELECT r FROM RoomTypes r WHERE r.typeName = :typeName"),
    @NamedQuery(name = "RoomTypes.findByBedType", query = "SELECT r FROM RoomTypes r WHERE r.bedType = :bedType"),
    @NamedQuery(name = "RoomTypes.findByMaxAdult", query = "SELECT r FROM RoomTypes r WHERE r.maxAdult = :maxAdult"),
    @NamedQuery(name = "RoomTypes.findByMaxChild", query = "SELECT r FROM RoomTypes r WHERE r.maxChild = :maxChild"),
    @NamedQuery(name = "RoomTypes.findByRate", query = "SELECT r FROM RoomTypes r WHERE r.rate = :rate")})
public class RoomTypes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RoomtypeId")
    private Integer roomtypeId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "TypeName")
    private String typeName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "BedType")
    private String bedType;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MaxAdult")
    private int maxAdult;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MaxChild")
    private int maxChild;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Rate")
    private int rate;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomTypeId")
    private Collection<PackagePricing> packagePricingCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomTypeId")
    private Collection<BookingHotels> bookingHotelsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomTypeId")
    private Collection<Bookings> bookingsCollection;

    public RoomTypes() {
    }

    public RoomTypes(Integer roomtypeId) {
        this.roomtypeId = roomtypeId;
    }

    public RoomTypes(Integer roomtypeId, String typeName, String bedType, int maxAdult, int maxChild, int rate) {
        this.roomtypeId = roomtypeId;
        this.typeName = typeName;
        this.bedType = bedType;
        this.maxAdult = maxAdult;
        this.maxChild = maxChild;
        this.rate = rate;
    }

    public Integer getRoomtypeId() {
        return roomtypeId;
    }

    public void setRoomtypeId(Integer roomtypeId) {
        this.roomtypeId = roomtypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public int getMaxAdult() {
        return maxAdult;
    }

    public void setMaxAdult(int maxAdult) {
        this.maxAdult = maxAdult;
    }

    public int getMaxChild() {
        return maxChild;
    }

    public void setMaxChild(int maxChild) {
        this.maxChild = maxChild;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    @XmlTransient
    public Collection<PackagePricing> getPackagePricingCollection() {
        return packagePricingCollection;
    }

    public void setPackagePricingCollection(Collection<PackagePricing> packagePricingCollection) {
        this.packagePricingCollection = packagePricingCollection;
    }

    @XmlTransient
    public Collection<BookingHotels> getBookingHotelsCollection() {
        return bookingHotelsCollection;
    }

    public void setBookingHotelsCollection(Collection<BookingHotels> bookingHotelsCollection) {
        this.bookingHotelsCollection = bookingHotelsCollection;
    }

    @XmlTransient
    public Collection<Bookings> getBookingsCollection() {
        return bookingsCollection;
    }

    public void setBookingsCollection(Collection<Bookings> bookingsCollection) {
        this.bookingsCollection = bookingsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (roomtypeId != null ? roomtypeId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RoomTypes)) {
            return false;
        }
        RoomTypes other = (RoomTypes) object;
        if ((this.roomtypeId == null && other.roomtypeId != null) || (this.roomtypeId != null && !this.roomtypeId.equals(other.roomtypeId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.RoomTypes[ roomtypeId=" + roomtypeId + " ]";
    }
    
}
