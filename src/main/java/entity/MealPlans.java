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
@Table(name = "meal_plans")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MealPlans.findAll", query = "SELECT m FROM MealPlans m"),
    @NamedQuery(name = "MealPlans.findByMealplanId", query = "SELECT m FROM MealPlans m WHERE m.mealplanId = :mealplanId"),
    @NamedQuery(name = "MealPlans.findByCode", query = "SELECT m FROM MealPlans m WHERE m.code = :code"),
    @NamedQuery(name = "MealPlans.findByDescription", query = "SELECT m FROM MealPlans m WHERE m.description = :description"),
    @NamedQuery(name = "MealPlans.findByRate", query = "SELECT m FROM MealPlans m WHERE m.rate = :rate")})
public class MealPlans implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "MealplanId")
    private Integer mealplanId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Code")
    private String code;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Description")
    private String description;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Rate")
    private int rate;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "mealplanId")
    private Collection<BookingHotels> bookingHotelsCollection;

    public MealPlans() {
    }

    public MealPlans(Integer mealplanId) {
        this.mealplanId = mealplanId;
    }

    public MealPlans(Integer mealplanId, String code, String description, int rate) {
        this.mealplanId = mealplanId;
        this.code = code;
        this.description = description;
        this.rate = rate;
    }

    public Integer getMealplanId() {
        return mealplanId;
    }

    public void setMealplanId(Integer mealplanId) {
        this.mealplanId = mealplanId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    @XmlTransient
    public Collection<BookingHotels> getBookingHotelsCollection() {
        return bookingHotelsCollection;
    }

    public void setBookingHotelsCollection(Collection<BookingHotels> bookingHotelsCollection) {
        this.bookingHotelsCollection = bookingHotelsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (mealplanId != null ? mealplanId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MealPlans)) {
            return false;
        }
        MealPlans other = (MealPlans) object;
        if ((this.mealplanId == null && other.mealplanId != null) || (this.mealplanId != null && !this.mealplanId.equals(other.mealplanId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.MealPlans[ mealplanId=" + mealplanId + " ]";
    }
    
}
