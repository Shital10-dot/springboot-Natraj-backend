package Natraj.example.Natraj.DTO;

import java.util.List;

public class DistributorResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String mobileNo;
    private String address;
    private Boolean status;

    private List<String> theaters;

    public DistributorResponseDTO(Long id,String name,String email,
                                  String mobileNo,String address,Boolean status,List<String> theaters){

        this.id=id;
        this.name=name;
        this.email=email;
        this.mobileNo=mobileNo;
        this.address=address;
        this.status=status;
        this.theaters=theaters;
    }

    public Long getId(){return id;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getMobileNo(){return mobileNo;}
    public String getAddress(){return address;}
    public Boolean getStatus(){return status;}
    public List<String> getTheaters(){return theaters;}
}