package Models.contracts;

import Models.House.house;
import Models.House.situation;
import Models.Users;
import Models.models;

import java.util.ArrayList;

public class Contract extends models {
    private static final long serialVersionUID = 1L;
    protected Users costumer;
    protected house thehouse;
    protected boolean isactive = true;
    contractType contractType;

    public Contract(Users costumer, house thehouse) {
        this.costumer = costumer;
        this.thehouse = thehouse;
        setID();
        setDbfile("Contracts");
    }

    public void Buy(){
        setContractType(contractType.Sale);
        double amount = this.thehouse.getPrice();
        Users owner = this.thehouse.getOwner();
        if(amount < this.costumer.getBallance()){
            this.thehouse.setSituation(null);
            this.costumer.decreaseBalance(amount);
            owner.increaseBalance(thehouse.getPrice());
            owner.update();
            this.thehouse.setOwner(this.costumer);
            System.out.println(this.thehouse.getOwner().getName());
            this.thehouse.update();
        } else {
            DeActive();
        }

    }


    public void rent(){
        setContractType(contractType.Rent);
        this.thehouse.setTenant(this.costumer);
        this.thehouse.setSituation(null);
        this.thehouse.update();
    }

    public void setContractType(contractType contractType) {
        this.contractType = contractType;
    }

    public void DeActive() {
        this.getThehouse().setSituation(situation.Just_for_rent);
        this.getThehouse().setTenant(null);
        this.isactive = false;
    }

    public house getThehouse() {
        return thehouse;
    }


    public Users getCostumer() {
        return costumer;
    }

    public contractType getContractType() {
        return contractType;
    }

    public String getDetails(){
        return "Owner \n:" + this.thehouse.getOwner().getName() + "Costumer :" + this.costumer.getName() +
                "\n================\n" + this.thehouse.getDetials();
    }
    public String getSimpleDetails(){
        return "owner :" + this.thehouse.getOwner().getName() + " monthly rent :"+this.thehouse.getMounthlyrent() + " ID :" + getID();
    }

    @Override
    public void save() {
        ArrayList<Contract> contracts = loadAll(getDbfile());
        contracts.add(this);
        saveAll(contracts , getDbfile());
    }

    @Override
    public void delete() {
        ArrayList<Contract> contracts = loadAll(getDbfile());
        Contract deleteItem = null;
         for (Contract i: contracts){
            if (i.getID().equals(this.getID())){
                deleteItem = i;
            }
        }
        contracts.remove(deleteItem);
        saveAll(contracts, getDbfile());


    }

    @Override
    public void update() {
        this.delete();
        this.save();
    }
}
