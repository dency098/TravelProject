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
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author TUF
 */
@Entity
@Table(name = "booking_hotels")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "BookingHotels.findAll", query = "SELECT b FROM BookingHotels b"),
    @NamedQuery(name = "BookingHotels.findByBookinghotelid", query = "SELECT b FROM BookingHotels b WHERE b.bookinghotelid = :bookinghotelid"),
    @NamedQuery(name = "BookingHotels.findByDaynumber", query = "SELECT b FROM BookingHotels b WHERE b.daynumber = :daynumber"),
    @NamedQuery(name = "BookingHotels.findByNights", query = "SELECT b FROM BookingHotels b WHERE b.nights = :nights"),
    @NamedQuery(name = "BookingHotels.findByPriceadult", query = "SELECT b FROM BookingHotels b WHERE b.priceadult = :priceadult"),
    @NamedQuery(name = "BookingHotels.findByPricechild", query = "SELECT b FROM BookingHotels b WHERE b.pricechild = :pricechild")})
public class BookingHotels implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Booking_hotel_id")
    private Integer bookinghotelid;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Day_number")
    private int daynumber;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Nights")
    private int nights;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Price_adult")
    private int priceadult;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Price_child")
    private int pricechild;
    @JoinColumn(name = "Hotel_Id", referencedColumnName = "Hotel_Id")
    @ManyToOne(optional = false)
    private Hotels hotelId;
    @JoinColumn(name = "MealplanId", referencedColumnName = "MealplanId")
    @ManyToOne(optional = false)
    private MealPlans mealplanId;
    @JoinColumn(name = "RoomTypeId", referencedColumnName = "RoomtypeId")
    @ManyToOne(optional = false)
    private RoomTypes roomTypeId;
    @JoinColumn(name = "BookingId", referencedColumnName = "BookingId")
    @ManyToOne(optional = false)
    private Bookings bookingId;

    public BookingHotels() {
    }

    public BookingHotels(Integer bookinghotelid) {
        this.bookinghotelid = bookinghotelid;
    }

    public BookingHotels(Integer bookinghotelid, int daynumber, int nights, int priceadult, int pricechild) {
        this.bookinghotelid = bookinghotelid;
        this.daynumber = daynumber;
        this.nights = nights;
        this.priceadult = priceadult;
        this.pricechild = pricechild;
    }

    public Integer getBookinghotelid() {
        return bookinghotelid;
    }

    public void setBookinghotelid(Integer bookinghotelid) {
        this.bookinghotelid = bookinghotelid;
    }

    public int getDaynumber() {
        return daynumber;
    }

    public void setDaynumber(int daynumber) {
        this.daynumber = daynumber;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public int getPriceadult() {
        return priceadult;
    }

    public void setPriceadult(int priceadult) {
        this.priceadult = priceadult;
    }

    public int getPricechild() {
        return pricechild;
    }

    public void setPricechild(int pricechild) {
        this.pricechild = pricechild;
    }

    public Hotels getHotelId() {
        return hotelId;
    }

    public void setHotelId(Hotels hotelId) {
        this.hotelId = hotelId;
    }

    public MealPlans getMealplanId() {
        return mealplanId;
    }

    public void setMealplanId(MealPlans mealplanId) {
        this.mealplanId = mealplanId;
    }

    public RoomTypes getRoomTypeId() {
        return roomTypeId;
    }

    public void setRoomTypeId(RoomTypes roomTypeId) {
        this.roomTypeId = roomTypeId;
    }

    public Bookings getBookingId() {
        return bookingId;
    }

    public void setBookingId(Bookings bookingId) {
        this.bookingId = bookingId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (bookinghotelid != null ? bookinghotelid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof BookingHotels)) {
            return false;
        }
        BookingHotels other = (BookingHotels) object;
        if ((this.bookinghotelid == null && other.bookinghotelid != null) || (this.bookinghotelid != null && !this.bookinghotelid.equals(other.bookinghotelid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.BookingHotels[ bookinghotelid=" + bookinghotelid + " ]";
    }
    
}
