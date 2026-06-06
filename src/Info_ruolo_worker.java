public class Info_ruolo_worker {

    private static String info_worker;

    public Info_ruolo_worker(String info_worker)
    {
        this.info_worker=info_worker;

    }

    public static Info_ruolo_worker set_Info_w(String info_worker)
    {
        return new Info_ruolo_worker (info_worker);
    }

    public static String getInfo_worker() {
        return info_worker;
    }
}
class Info_ruolo_manager
{
    private static String info_manager;

    public Info_ruolo_manager(String info_manager)
    {
        this.info_manager=info_manager;

    }

    public static Info_ruolo_manager set_Info_m(String info_manager)
    {
        return new Info_ruolo_manager (info_manager);
    }

    public static String getInfo_manager() {
        return info_manager;
    }
}

class Info_ruolo_executive
{
    private static String info_executive;

    public Info_ruolo_executive(String info_executive)
    {
        this.info_executive=info_executive;

    }

    public static Info_ruolo_executive set_Info_m(String info_executive)
    {
        return new Info_ruolo_executive (info_executive);
    }

    public static String getInfo_executive() {
        return info_executive;
    }
}
