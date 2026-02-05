

abstract class Plane
{
    abstract void takeoff();
    abstract void fly();
    void land()
    {
        System.out.println("Plane is Landing");
    }
}

abstract class Cargoplane1 extends Plane{
     //abstract void takeoff();
     //abstract void fly();
     void carryGood()
     {
        System.out.println("Cargo Plane carry goods");
     }
}

class CargoPlane extends Plane{
    @Override
    void takeoff()
    {
       System.err.println("Cargo Plane took off");
    }
    @Override
    void fly()
    {
        System.err.println("Cargo Plane is flying at lower heights");
    }

    void carrygoods()
    {
        System.err.println("Cargo Plane carry goods");
    }
}


class PassengerPlane extends Plane{
    @Override
    void takeoff()
    {
        System.err.println("Passenger Plane Took off");
    }
    @Override
    void fly()
    {
        System.err.println("Passenger plane is flying at medoium heights ");
    }
    void carryPaseenger()
    {
        System.err.println("Passenger Plane carry Passengers");
    }

}

class FighterPlane extends Plane{
    @Override
    void takeoff()
    {
        System.err.println("Fighter Plane Took off");
    }
    @Override
    void fly()
    {
        System.err.println("Fighter Plane is flying at great heights");
    }
    void carryWeapons()
    {
        System.err.println("Fighter Plane carry weapons");
    }
}
class Airport
{
    void permit(Plane ref)
    {
        ref.takeoff();
        ref.fly();
        ref.land();
    }
}
public class Abstraction1 {
    public static void main(String[] args) {
        // Plane plane=new Plane();
        Plane refplane = new Plane() 
        {
            
                @Override
                void takeoff()
                {
                    System.out.println("Plane Took off");
                }

                void fly()
                {
                    System.out.println("Plane is flying");
                }
            
        };

        System.err.println(refplane);
        refplane.takeoff();
        refplane.fly();
        refplane.land();
        System.err.println("-----------------------------");
        Plane refplane2=refplane;
        System.err.println("refPlane2");
        refplane2.takeoff();
        refplane2.fly();
        refplane2.land();
        System.err.println("------------------------");
        CargoPlane cp=new CargoPlane();
        PassengerPlane pp=new PassengerPlane();
        FighterPlane fp=new FighterPlane();
        Airport airport=new Airport();
        System.err.println("==============Cargo Plane===========");
        airport.permit(cp);
        cp.carrygoods();
        System.err.println("----------------------------");
        System.err.println("-------------Passenger Plane---------------");
        airport.permit(pp);
        pp.carryPaseenger();
        System.err.println("----------------------------------------");
        System.err.println("---------------Fighter Plane-------------");
        airport.permit(fp);
        fp.carryWeapons();
    }
}
