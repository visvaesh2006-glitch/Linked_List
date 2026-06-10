package OOPS.OOP4;

import OPS.obj;

public class accessmod {

      protected int rollnum;
      protected String name;
      protected boolean pass;

    public accessmod() {
        this.rollnum = 0;
    }

    public accessmod(String name, boolean pass, int rollnum) {
        this.name = name;
        this.pass = pass;
        this.rollnum = rollnum;
    }

    public String getName() {
        return name;
    }

    public boolean isPass() {
        return pass;
    }

    public int getRollnum() {
        return rollnum;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPass(boolean pass) {
        this.pass = pass;
    }

    public void setRollnum(int rollnum) {
        this.rollnum = rollnum;
    }
}

class another{

    static void main(String[] args) {
        accessmod obj = new accessmod();

    }



}




