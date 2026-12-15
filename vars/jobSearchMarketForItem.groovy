def call(){
    return node{
        // getting all TYR ZONES url list
        def ALL_TYR_ZONES_URLS = defGetListOfAllTyrZoneFiles() // json array

        def PROJECT_DESCRIPTION = "";
        
        PROJECT_DESCRIPTION +=  params.ITEM_TO_SEARCH+"\n";
        
        ALL_TYR_ZONES_URLS.each(){CURRENT_ZONE_URL ->
            echo CURRENT_ZONE_URL
            
            // PROJECT_DESCRIPTION +=  CURRENT_ZONE_URL.split("/market/tyr/").last().split(".json").first()+"\n";    
            // search for item at each zone then log to console output
            defSearchZoneFileForItem(CURRENT_ZONE_URL,params.ITEM_TO_SEARCH).each(){ITEM ->
                def DATA_FOUND = CURRENT_ZONE_URL.split("/market/tyr/").last().split(".json").first()+" ${ITEM.price} ${ITEM.quantity}" // defConverToDayTimeFormat((long)ITEM.last_seen)
                echo DATA_FOUND;
                PROJECT_DESCRIPTION += DATA_FOUND+"\n";
            };
        }

        // set build description with result
        currentBuild.rawBuild.project.description = PROJECT_DESCRIPTION;
    }
}
