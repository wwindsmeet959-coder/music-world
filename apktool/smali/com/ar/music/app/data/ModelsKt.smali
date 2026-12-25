.class public final Lcom/ar/music/app/data/ModelsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final ART_STYLES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final FALLBACK_PALETTE_KEY:Ljava/lang/String; = "slate"

.field private static final MOOD_DEFS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/MoodDef;",
            ">;"
        }
    .end annotation
.end field

.field private static final MOOD_IDS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final PALETTES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/Palette;",
            ">;"
        }
    .end annotation
.end field

.field private static final PALETTE_MAP:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/Palette;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 39

    const-string v9, "intense"

    const-string v10, "normal"

    const-string v0, "sad"

    const-string v1, "romantic"

    const-string v2, "party"

    const-string v3, "happy"

    const-string v4, "chill"

    const-string v5, "focus"

    const-string v6, "workout"

    const-string v7, "devotional"

    const-string v8, "nostalgic"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/ModelsKt;->MOOD_IDS:Ljava/util/List;

    new-instance v1, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Sad"

    const-string v2, "Heartbreak, tears, letting go"

    const-string v3, "sad"

    invoke-direct {v1, v3, v0, v2}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Romance"

    const-string v3, "Love songs and slow dances"

    const-string v4, "romantic"

    invoke-direct {v2, v4, v0, v3}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Party"

    const-string v4, "Dance floors, DJs and celebrations"

    const-string v5, "party"

    invoke-direct {v3, v5, v0, v4}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Chill"

    const-string v5, "Lo-fi, acoustic and slow evenings"

    const-string v6, "chill"

    invoke-direct {v4, v6, v0, v5}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v5, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Feel good"

    const-string v6, "Sunshine, smiles and good vibes"

    const-string v7, "happy"

    invoke-direct {v5, v7, v0, v6}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v6, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Focus"

    const-string v7, "Study, work and deep concentration"

    const-string v8, "focus"

    invoke-direct {v6, v8, v0, v7}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v7, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Workout"

    const-string v8, "Gym, running and high energy"

    const-string v9, "workout"

    invoke-direct {v7, v9, v0, v8}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v8, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Devotional"

    const-string v9, "Bhajans, Sufi, qawwali and prayers"

    const-string v10, "devotional"

    invoke-direct {v8, v10, v0, v9}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v9, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Intense"

    const-string v10, "Rock, rap, rage and gaming"

    const-string v11, "intense"

    invoke-direct {v9, v11, v0, v10}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v10, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Nostalgic"

    const-string v11, "Old classics and throwbacks"

    const-string v12, "nostalgic"

    invoke-direct {v10, v12, v0, v11}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v11, Lcom/ar/music/app/data/MoodDef;

    const-string v0, "Normal"

    const-string v12, "Everyday hits and popular songs"

    const-string v13, "normal"

    invoke-direct {v11, v13, v0, v12}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array/range {v1 .. v11}, [Lcom/ar/music/app/data/MoodDef;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, Lr2/x;->n(I)I

    move-result v2

    const/16 v3, 0x10

    if-ge v2, v3, :cond_0

    move v2, v3

    :cond_0
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/ar/music/app/data/MoodDef;

    invoke-virtual {v5}, Lcom/ar/music/app/data/MoodDef;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    sput-object v4, Lcom/ar/music/app/data/ModelsKt;->MOOD_DEFS:Ljava/util/Map;

    new-instance v0, Lcom/ar/music/app/data/Palette;

    const-string v12, "#FFD8A8"

    const-string v13, "#FFF8EF"

    const-string v7, "coral"

    const-string v8, "#231512"

    const-string v9, "#F7D9C4"

    const-string v10, "#EE9B78"

    const-string v11, "#E8623C"

    move-object v6, v0

    invoke-direct/range {v6 .. v13}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v7, Lcom/ar/music/app/data/Palette;

    const-string v20, "#FFE9B8"

    const-string v21, "#F4F9FF"

    const-string v15, "cobalt"

    const-string v16, "#0B1730"

    const-string v17, "#BBD7F2"

    const-string v18, "#5E93D8"

    const-string v19, "#1F5BC4"

    move-object v14, v7

    invoke-direct/range {v14 .. v21}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v8, Lcom/ar/music/app/data/Palette;

    const-string v28, "#F4C98B"

    const-string v29, "#FBF9EF"

    const-string v23, "olive"

    const-string v24, "#1E2416"

    const-string v25, "#DDE3C4"

    const-string v26, "#A5B27A"

    const-string v27, "#5E6B3A"

    move-object/from16 v22, v8

    invoke-direct/range {v22 .. v29}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lcom/ar/music/app/data/Palette;

    const-string v15, "#F8D8A0"

    const-string v16, "#F1FBF9"

    const-string v10, "teal"

    const-string v11, "#07201F"

    const-string v12, "#B8E2DC"

    const-string v13, "#47A9A2"

    const-string v14, "#0E7B7A"

    move-object v9, v2

    invoke-direct/range {v9 .. v16}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v10, Lcom/ar/music/app/data/Palette;

    const-string v23, "#F8E2BE"

    const-string v24, "#FFF8F6"

    const-string v18, "rose"

    const-string v19, "#2B171C"

    const-string v20, "#F3D4D2"

    const-string v21, "#D99391"

    const-string v22, "#A63E4A"

    move-object/from16 v17, v10

    invoke-direct/range {v17 .. v24}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v11, Lcom/ar/music/app/data/Palette;

    const-string v31, "#FFF0C9"

    const-string v32, "#FFF9EC"

    const-string v26, "amber"

    const-string v27, "#281A0C"

    const-string v28, "#F6D9A8"

    const-string v29, "#E0A14A"

    const-string v30, "#B4621A"

    move-object/from16 v25, v11

    invoke-direct/range {v25 .. v32}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Lcom/ar/music/app/data/Palette;

    const-string v18, "#FFF4C7"

    const-string v19, "#FFFBEF"

    const-string v13, "saffron"

    const-string v14, "#2A1B06"

    const-string v15, "#FFE08A"

    const-string v16, "#FFB33E"

    const-string v17, "#E65A1F"

    move-object v12, v4

    invoke-direct/range {v12 .. v19}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v13, Lcom/ar/music/app/data/Palette;

    const-string v26, "#F4E1B7"

    const-string v27, "#F6F9FC"

    const-string v21, "slate"

    const-string v22, "#141C26"

    const-string v23, "#CBD6E2"

    const-string v24, "#7F95AE"

    const-string v25, "#3B5372"

    move-object/from16 v20, v13

    invoke-direct/range {v20 .. v27}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v14, Lcom/ar/music/app/data/Palette;

    const-string v34, "#F1D9A7"

    const-string v35, "#F7FBF7"

    const-string v29, "forest"

    const-string v30, "#102019"

    const-string v31, "#C9DCCB"

    const-string v32, "#6D9C80"

    const-string v33, "#245B43"

    move-object/from16 v28, v14

    invoke-direct/range {v28 .. v35}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v5, Lcom/ar/music/app/data/Palette;

    const-string v21, "#F4F0E6"

    const-string v22, "#FCFBF7"

    const-string v16, "mono"

    const-string v17, "#141414"

    const-string v18, "#E9E7E1"

    const-string v19, "#B8B4AB"

    const-string v20, "#F2442E"

    move-object v15, v5

    invoke-direct/range {v15 .. v22}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v16, Lcom/ar/music/app/data/Palette;

    const-string v29, "#F6DDBF"

    const-string v30, "#FCF7FB"

    const-string v24, "plum"

    const-string v25, "#21161F"

    const-string v26, "#E4D0DF"

    const-string v27, "#B58BB2"

    const-string v28, "#76436F"

    move-object/from16 v23, v16

    invoke-direct/range {v23 .. v30}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v17, Lcom/ar/music/app/data/Palette;

    const-string v37, "#FBE8B5"

    const-string v38, "#F7FDFA"

    const-string v32, "mint"

    const-string v33, "#0D2521"

    const-string v34, "#D5EFE3"

    const-string v35, "#8FD0B6"

    const-string v36, "#2C8C72"

    move-object/from16 v31, v17

    invoke-direct/range {v31 .. v38}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array/range {v6 .. v17}, [Lcom/ar/music/app/data/Palette;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, Lr2/x;->n(I)I

    move-result v2

    if-ge v2, v3, :cond_2

    move v2, v3

    :cond_2
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/ar/music/app/data/Palette;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lr2/l;->Y(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/ModelsKt;->PALETTES:Ljava/util/List;

    invoke-static {v0, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v1}, Lr2/x;->n(I)I

    move-result v1

    if-ge v1, v3, :cond_4

    goto :goto_2

    :cond_4
    move v3, v1

    :goto_2
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ar/music/app/data/Palette;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_5
    sput-object v1, Lcom/ar/music/app/data/ModelsKt;->PALETTE_MAP:Ljava/util/Map;

    const-string v14, "totem"

    const-string v15, "echo"

    const-string v4, "orbit"

    const-string v5, "ripple"

    const-string v6, "horizon"

    const-string v7, "bloom"

    const-string v8, "veil"

    const-string v9, "tide"

    const-string v10, "fold"

    const-string v11, "paper"

    const-string v12, "solar"

    const-string v13, "monolith"

    filled-new-array/range {v4 .. v15}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/ModelsKt;->ART_STYLES:Ljava/util/List;

    return-void
.end method

.method public static final albumsFromTracks(Ljava/util/Collection;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/ar/music/app/data/Track;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/Album;",
            ">;"
        }
    .end annotation

    const-string v0, "tracks"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getAlbumId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    const-string v3, "Single"

    :cond_2
    move-object v5, v3

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v8, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ar/music/app/data/Track;

    invoke-virtual {v9}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getPaletteKey()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtStyle()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    move-object v11, v2

    goto :goto_3

    :cond_5
    const/4 v1, 0x0

    move-object v11, v1

    :goto_3
    new-instance v1, Lcom/ar/music/app/data/Album;

    move-object v3, v1

    invoke-direct/range {v3 .. v11}, Lcom/ar/music/app/data/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :cond_6
    return-object p0
.end method

.method public static final artistsFromTracks(Ljava/util/Collection;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/ar/music/app/data/Track;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/Artist;",
            ">;"
        }
    .end annotation

    const-string v0, "tracks"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v6, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/Track;

    invoke-virtual {v7}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    move-object v7, v3

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    move-object v7, v1

    :goto_3
    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getPaletteKey()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtStyle()Ljava/lang/String;

    move-result-object v9

    new-instance v1, Lcom/ar/music/app/data/Artist;

    move-object v3, v1

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/Artist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    return-object p0
.end method

.method public static final asColor(Ljava/lang/String;)J
    .locals 3

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    invoke-static {p0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, Lc0/p;->c(I)J

    move-result-wide v0

    new-instance p0, Lc0/u;

    invoke-direct {p0, v0, v1}, Lc0/u;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p0

    :goto_0
    sget-wide v0, Lc0/u;->c:J

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    instance-of v0, p0, Lq2/k;

    if-eqz v0, :cond_0

    move-object p0, v2

    :cond_0
    check-cast p0, Lc0/u;

    iget-wide v0, p0, Lc0/u;->a:J

    return-wide v0
.end method

.method public static final formatBytes(J)Ljava/lang/String;
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-gtz v0, :cond_0

    const-string p0, ""

    goto :goto_0

    :cond_0
    const-wide/32 v0, 0x100000

    cmp-long v0, p0, v0

    if-ltz v0, :cond_1

    long-to-double p0, p0

    const-wide/high16 v0, 0x4130000000000000L    # 1048576.0

    div-double/2addr p0, v0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x1

    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%.1f MB"

    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_1
    long-to-double p0, p0

    const-wide/high16 v0, 0x4090000000000000L    # 1024.0

    div-double/2addr p0, v0

    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    move-result-wide p0

    const-wide/16 v0, 0x1

    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " KB"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static final formatDuration(Ljava/lang/Number;)Ljava/lang/String;
    .locals 6

    const-string v0, "seconds"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->isInfinite(D)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result p0

    if-nez p0, :cond_0

    const-wide/16 v2, 0x0

    cmpl-double p0, v0, v2

    if-lez p0, :cond_0

    double-to-long v0, v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    const/16 p0, 0x3c

    int-to-long v2, p0

    div-long v4, v0, v2

    rem-long/2addr v0, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object p0

    const/4 v0, 0x2

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    const-string v0, "%d:%02d"

    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final getART_STYLES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->ART_STYLES:Ljava/util/List;

    return-object v0
.end method

.method public static final getMOOD_DEFS()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/MoodDef;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->MOOD_DEFS:Ljava/util/Map;

    return-object v0
.end method

.method public static final getMOOD_IDS()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->MOOD_IDS:Ljava/util/List;

    return-object v0
.end method

.method public static final getPALETTES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/Palette;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->PALETTES:Ljava/util/List;

    return-object v0
.end method

.method public static final hash36(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    const-string v0, "input"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x1505

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    shl-int/lit8 v4, v1, 0x5

    add-int/2addr v4, v1

    add-int v1, v4, v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    int-to-long v0, v1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    const/16 p0, 0x24

    invoke-static {v0, v1, p0}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {v0, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final moodLabel(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->MOOD_DEFS:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ar/music/app/data/MoodDef;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/ar/music/app/data/MoodDef;->getLabel()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    :cond_0
    const-string p0, "Normal"

    :cond_1
    return-object p0
.end method

.method public static final paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ModelsKt;->PALETTE_MAP:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ar/music/app/data/Palette;

    if-nez p0, :cond_0

    const-string p0, "slate"

    invoke-static {p0, v0}, Lr2/x;->l(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ar/music/app/data/Palette;

    :cond_0
    return-object p0
.end method
