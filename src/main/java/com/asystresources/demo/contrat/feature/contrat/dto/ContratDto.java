package com.asystresources.demo.contrat.feature.contrat.dto;

public class ContratDto {

    private Long id;
    private Long clientId;
    private String produit;

    public ContratDto() {
    }

    public ContratDto(Long id, Long clientId, String produit) {
        this.id = id;
        this.clientId = clientId;
        this.produit = produit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getProduit() {
        return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }
}
