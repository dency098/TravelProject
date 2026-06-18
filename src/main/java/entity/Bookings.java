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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author TUF
 */
@Entity
@Table(name = "bookings")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Bookings.findAll", query = "SELECT b FROM Bookings b"),
    @NamedQuery(name = "Bookings.findByBookingId", query = "SELECT b FROM Bookings b WHERE b.bookingId = :bookingId"),
    @NamedQuery(name = "Bookings.findByStartdate", query = "SELECT b FROM Bookings b WHERE b.startdate = :startdate"),
    @NamedQuery(name = "Bookings.findByEnddate", query = "SELECT b FROM Bookings b WHERE b.enddate = :enddate"),
    @NamedQuery(name = "Bookings.findByNumadults", query = "SELECT b FROM Bookings b WHERE b.numadults = :numadults"),
    @NamedQuery(name = "Bookings.findByNumchildren", query = "SELECT b FROM Bookings b WHERE b.numchildren = :numchildren"),
    @NamedQuery(name = "Bookings.findByTotalprice", query = "SELECT b FROM Bookings b WHERE b.totalprice = :totalprice"),
    @NamedQuery(name = "Bookings.findByBookingstatus", query = "SELECT b FROM Bookings b WHERE b.bookingstatus = :bookingstatus"),
    @NamedQuery(name = "Bookings.findByCreatedat", query = "SELECT b FROM Bookings b WHERE b.createdat = :createdat"),
    @NamedQuery(name = "Bookings.findByNoOfRooms", query = "SELECT b FROM Bookings b WHERE b.noOfRooms = :noOfRooms"),
    @NamedQuery(name = "Bookings.findByExtraBed", query = "SELECT b FROM Bookings b WHERE b.extraBed = :extraBed")})
public class Bookings implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "BookingId")
    private Integer bookingId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Start_date")
    @Temporal(TemporalType.DATE)
    private Date startdate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "End_date")
    @Temporal(TemporalType.DATE)
    private Date enddate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Num_adults")
    private int numadults;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Num_children")
    private int numchildren;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Total_price")
    private long totalprice;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "Booking_status")
    private String bookingstatus;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdat;
    @Basic(optional = false)
    @NotNull
    @Column(name = "no_of_rooms")
    private int noOfRooms;
    @Basic(optional = false)
    @NotNull
    @Column(name = "extra_bed")
    private int extraBed;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "bookingId")
    private Collection<BookingHotels> bookingHotelsCollection;
    @JoinColumn(name = "UserId", referencedColumnName = "userId")
    @ManyToOne(optional = false)
    private User userId;
    @JoinColumn(name = "Hotel_Id", referencedColumnName = "Hotel_Id")
    @ManyToOne(optional = false)
    private Hotels hotelId;
    @JoinColumn(name = "PackageId", referencedColumnName = "packageId")
    @ManyToOne(optional = false)
    private Packages packageId;
    @JoinColumn(name = "RoomTypeId", referencedColumnName = "RoomtypeId")
    @ManyToOne(optional = false)
    private RoomTypes roomTypeId;

    public Bookings() {
    }

    public Bookings(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Bookings(Integer bookingId, Date startdate, Date enddate, int numadults, int numchildren, long totalprice, String bookingstatus, Date createdat, int noOfRooms, int extraBed) {
        this.bookingId = bookingId;
        this.startdate = startdate;
        this.enddate = enddate;
        this.numadults = numadults;
        this.numchildren = numchildren;
        this.totalprice = totalprice;
        this.bookingstatus = bookingstatus;
        this.createdat = createdat;
        this.noOfRooms = noOfRooms;
        this.extraBed = extraBed;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Date getStartdate() {
        return startdate;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public Date getEnddate() {
        return enddate;
    }

    public void setEnddate(Date enddate) {
        this.enddate = enddate;
    }

    public int getNumadults() {
        return numadults;
    }

    public void setNumadults(int numadults) {
        this.numadults = numadults;
    }

    public int getNumchildren() {
        return numchildren;
    }

    public void setNumchildren(int numchildren) {
        this.numchildren = numchildren;
    }

    public long getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(long totalprice) {
        this.totalprice = totalprice;
    }

    public String getBookingstatus() {
        return bookingstatus;
    }

    public void setBookingstatus(String bookingstatus) {
        this.bookingstatus = bookingstatus;
    }

    public Date getCreatedat() {
        return createdat;
    }

    public void setCreatedat(Date createdat) {
        this.createdat = createdat;
    }

    public int getNoOfRooms() {
        return noOfRooms;
    }

    public void setNoOfRooms(int noOfRooms) {
        this.noOfRooms = noOfRooms;
    }

    public int getExtraBed() {
        return extraBed;
    }

    public void setExtraBed(int extraBed) {
        this.extraBed = extraBed;
    }

    @XmlTransient
    public Collection<BookingHotels> getBookingHotelsCollection() {
        return bookingHotelsCollection;
    }

    public void setBookingHotelsCollection(Collection<BookingHotels> bookingHotelsCollection) {
        this.bookingHotelsCollection = bookingHotelsCollection;
    }

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public Hotels getHotelId() {
        return hotelId;
    }

    public void setHotelId(Hotels hotelId) {
        this.hotelId = hotelId;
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
        hash += (bookingId != null ? bookingId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Bookings)) {
            return false;
        }
        Bookings other = (Bookings) object;
        if ((this.bookingId == null && other.bookingId != null) || (this.bookingId != null && !this.bookingId.equals(other.bookingId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Bookings[ bookingId=" + bookingId + " ]";
    }
    
}
