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
@Table(name = "package_pricing")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PackagePricing.findAll", query = "SELECT p FROM PackagePricing p"),
    @NamedQuery(name = "PackagePricing.findByPriceId", query = "SELECT p FROM PackagePricing p WHERE p.priceId = :priceId"),
    @NamedQuery(name = "PackagePricing.findByOccupanttype", query = "SELECT p FROM PackagePricing p WHERE p.occupanttype = :occupanttype"),
    @NamedQuery(name = "PackagePricing.findByStarRating", query = "SELECT p FROM PackagePricing p WHERE p.starRating = :starRating"),
    @NamedQuery(name = "PackagePricing.findByPriceperperson", query = "SELECT p FROM PackagePricing p WHERE p.priceperperson = :priceperperson")})
public class PackagePricing implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PriceId")
    private Integer priceId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 14)
    @Column(name = "Occupant_type")
    private String occupanttype;
    @Basic(optional = false)
    @NotNull
    @Column(name = "StarRating")
    private Character starRating;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Price_per_person")
    private long priceperperson;
    @JoinColumn(name = "PackageId", referencedColumnName = "packageId")
    @ManyToOne(optional = false)
    private Packages packageId;
    @JoinColumn(name = "RoomTypeId", referencedColumnName = "RoomtypeId")
    @ManyToOne(optional = false)
    private RoomTypes roomTypeId;

    public PackagePricing() {
    }

    public PackagePricing(Integer priceId) {
        this.priceId = priceId;
    }

    public PackagePricing(Integer priceId, String occupanttype, Character starRating, long priceperperson) {
        this.priceId = priceId;
        this.occupanttype = occupanttype;
        this.starRating = starRating;
        this.priceperperson = priceperperson;
    }

    public Integer getPriceId() {
        return priceId;
    }

    public void setPriceId(Integer priceId) {
        this.priceId = priceId;
    }

    public String getOccupanttype() {
        return occupanttype;
    }

    public void setOccupanttype(String occupanttype) {
        this.occupanttype = occupanttype;
    }

    public Character getStarRating() {
        return starRating;
    }

    public void setStarRating(Character starRating) {
        this.starRating = starRating;
    }

    public long getPriceperperson() {
        return priceperperson;
    }

    public void setPriceperperson(long priceperperson) {
        this.priceperperson = priceperperson;
    }

    public Packages getPackageId() {
        return packageId;
    }

    public void setPackageId(Packages packageId) {
        this.packageId = packageId;
    }

    public RoomTypes getRoomTypeId() {
        return roomTypeId;
    }

    public void setRoomTypeId(RoomTypes roomTypeId) {
        this.roomTypeId = roomTypeId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (priceId != null ? priceId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PackagePricing)) {
            return false;
        }
        PackagePricing other = (PackagePricing) object;
        if ((this.priceId == null && other.priceId != null) || (this.priceId != null && !this.priceId.equals(other.priceId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.PackagePricing[ priceId=" + priceId + " ]";
    }
    
}
