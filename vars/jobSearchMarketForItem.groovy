def call(){
    return node{
        // getting all TYR ZONES url list
        def ALL_TYR_ZONES_URLS = defGetListOfAllTyrZoneFiles() // json array
        
            ALL_TYR_ZONES_URLS.each(){CURRENT_ZONE_URL ->
                echo CURRENT_ZONE_URL
                // search for item at each zone then log to console output
                defSearchZoneFileForItem(CURRENT_ZONE_URL,params.ITEM_TO_SEARCH).each(){ITEM ->
                    echo (defConverToDayTimeFormat((long)ITEM.last_seen) + " " + ITEM.price + " " + ITEM.quantity + " " + params.ITEM_TO_SEARCH)
                };
            }
        
    }
}
