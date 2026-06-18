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
import jakarta.persistence.Lob;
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
@Table(name = "packages")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Packages.findAll", query = "SELECT p FROM Packages p"),
    @NamedQuery(name = "Packages.findByPackageId", query = "SELECT p FROM Packages p WHERE p.packageId = :packageId"),
    @NamedQuery(name = "Packages.findByPackageName", query = "SELECT p FROM Packages p WHERE p.packageName = :packageName"),
    @NamedQuery(name = "Packages.findByShortDescription", query = "SELECT p FROM Packages p WHERE p.shortDescription = :shortDescription"),
    @NamedQuery(name = "Packages.findByDefaultNights", query = "SELECT p FROM Packages p WHERE p.defaultNights = :defaultNights"),
    @NamedQuery(name = "Packages.findByDefaultDays", query = "SELECT p FROM Packages p WHERE p.defaultDays = :defaultDays"),
    @NamedQuery(name = "Packages.findByImg", query = "SELECT p FROM Packages p WHERE p.img = :img")})
public class Packages implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "packageId")
    private Integer packageId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2000)
    @Column(name = "PackageName")
    private String packageName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2000)
    @Column(name = "ShortDescription")
    private String shortDescription;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Description")
    private String description;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Highlights")
    private String highlights;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DefaultNights")
    private int defaultNights;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DefaultDays")
    private int defaultDays;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "ImportantNote")
    private String importantNote;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2000)
    @Column(name = "img")
    private String img;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<PackagePricing> packagePricingCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<PackageItineraryDays> packageItineraryDaysCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<ItenarySchedule> itenaryScheduleCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<Bookings> bookingsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<PacakgePoints> pacakgePointsCollection;

    public Packages() {
    }

    public Packages(Integer packageId) {
        this.packageId = packageId;
    }

    public Packages(Integer packageId, String packageName, String shortDescription, String description, String highlights, int defaultNights, int defaultDays, String importantNote, String img) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.shortDescription = shortDescription;
        this.description = description;
        this.highlights = highlights;
        this.defaultNights = defaultNights;
        this.defaultDays = defaultDays;
        this.importantNote = importantNote;
        this.img = img;
    }

    public Integer getPackageId() {
        return packageId;
    }

    public void setPackageId(Integer packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getHighlights() {
        return highlights;
    }

    public void setHighlights(String highlights) {
        this.highlights = highlights;
    }

    public int getDefaultNights() {
        return defaultNights;
    }

    public void setDefaultNights(int defaultNights) {
        this.defaultNights = defaultNights;
    }

    public int getDefaultDays() {
        return defaultDays;
    }

    public void setDefaultDays(int defaultDays) {
        this.defaultDays = defaultDays;
    }

    public String getImportantNote() {
        return importantNote;
    }

    public void setImportantNote(String importantNote) {
        this.importantNote = importantNote;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    @XmlTransient
    public Collection<PackagePricing> getPackagePricingCollection() {
        return packagePricingCollection;
    }

    public void setPackagePricingCollection(Collection<PackagePricing> packagePricingCollection) {
        this.packagePricingCollection = packagePricingCollection;
    }

    @XmlTransient
    public Collection<PackageItineraryDays> getPackageItineraryDaysCollection() {
        return packageItineraryDaysCollection;
    }

    public void setPackageItineraryDaysCollection(Collection<PackageItineraryDays> packageItineraryDaysCollection) {
        this.packageItineraryDaysCollection = packageItineraryDaysCollection;
    }

    @XmlTransient
    public Collection<ItenarySchedule> getItenaryScheduleCollection() {
        return itenaryScheduleCollection;
    }

    public void setItenaryScheduleCollection(Collection<ItenarySchedule> itenaryScheduleCollection) {
        this.itenaryScheduleCollection = itenaryScheduleCollection;
    }

    @XmlTransient
    public Collection<Bookings> getBookingsCollection() {
        return bookingsCollection;
    }

    public void setBookingsCollection(Collection<Bookings> bookingsCollection) {
        this.bookingsCollection = bookingsCollection;
    }

    @XmlTransient
    public Collection<PacakgePoints> getPacakgePointsCollection() {
        return pacakgePointsCollection;
    }

    public void setPacakgePointsCollection(Collection<PacakgePoints> pacakgePointsCollection) {
        this.pacakgePointsCollection = pacakgePointsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (packageId != null ? packageId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Packages)) {
            return false;
        }
        Packages other = (Packages) object;
        if ((this.packageId == null && other.packageId != null) || (this.packageId != null && !this.packageId.equals(other.packageId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Packages[ packageId=" + packageId + " ]";
    }
    
}
