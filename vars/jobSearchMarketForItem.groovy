def call(){
    return node{
        // getting all TYR ZONES url list
        def ALL_TYR_ZONES_URLS = defGetListOfAllTyrZoneFiles() // json array

        def PROJECT_DESCRIPTION = "<br>\n";
        
        ALL_TYR_ZONES_URLS.each(){CURRENT_ZONE_URL ->
            echo CURRENT_ZONE_URL
            // search for item at each zone then log to console output
            defSearchZoneFileForItem(CURRENT_ZONE_URL,params.ITEM_TO_SEARCH).each(){ITEM ->
                PROJECT_DESCRIPTION += ITEM+"\n";
                def DATA_FOUND = (defConverToDayTimeFormat((long)ITEM.last_seen) + " " + ITEM.price + " " + ITEM.quantity + " " + params.ITEM_TO_SEARCH)
                echo DATA_FOUND;
                PROJECT_DESCRIPTION += DATA_FOUND+"\n";
            };
        }

        // set build description with result
        currentBuild.rawBuild.project.description = PROJECT_DESCRIPTION + "\n/<br>";
    }
}
