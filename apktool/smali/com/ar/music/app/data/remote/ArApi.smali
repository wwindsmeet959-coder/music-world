.class public final Lcom/ar/music/app/data/remote/ArApi;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final client:Lh3/s;

.field private final lrc:Lcom/ar/music/app/data/remote/LrcLibClient;

.field private final music:Lcom/ar/music/app/data/remote/YtMusicClient;

.field private final resolver:Lcom/ar/music/app/data/remote/StreamResolver;


# direct methods
.method public constructor <init>(Lh3/s;Lcom/ar/music/app/data/remote/YtMusicClient;Lcom/ar/music/app/data/remote/StreamResolver;Lcom/ar/music/app/data/remote/LrcLibClient;)V
    .locals 1

    const-string v0, "client"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "music"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "resolver"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lrc"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi;->client:Lh3/s;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi;->music:Lcom/ar/music/app/data/remote/YtMusicClient;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/ArApi;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ArApi;->lrc:Lcom/ar/music/app/data/remote/LrcLibClient;

    return-void
.end method

.method public static final synthetic access$getClient$p(Lcom/ar/music/app/data/remote/ArApi;)Lh3/s;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/remote/ArApi;->client:Lh3/s;

    return-object p0
.end method

.method public static final synthetic access$getLrc$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/LrcLibClient;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/remote/ArApi;->lrc:Lcom/ar/music/app/data/remote/LrcLibClient;

    return-object p0
.end method

.method public static final synthetic access$getMusic$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/YtMusicClient;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/remote/ArApi;->music:Lcom/ar/music/app/data/remote/YtMusicClient;

    return-object p0
.end method

.method public static final synthetic access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/remote/ArApi;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    return-object p0
.end method

.method public static final synthetic access$mapMusicError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/MusicException;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArApiException;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi;->mapMusicError(Lcom/ar/music/app/data/remote/MusicException;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$mapStreamError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;
    .locals 0

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/ArApi;->mapStreamError(Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$parseLyrics(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/Track;Lorg/json/JSONObject;)Lcom/ar/music/app/data/LyricsDoc;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi;->parseLyrics(Lcom/ar/music/app/data/Track;Lorg/json/JSONObject;)Lcom/ar/music/app/data/LyricsDoc;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$qualityLabel(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/ResolvedStream;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/ArApi;->qualityLabel(Lcom/ar/music/app/data/remote/ResolvedStream;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$toTrack(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;)Lcom/ar/music/app/data/Track;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi;->toTrack(Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;)Lcom/ar/music/app/data/Track;

    move-result-object p0

    return-object p0
.end method

.method private final estimateWords(IILjava/lang/String;)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;"
        }
    .end annotation

    move/from16 v0, p1

    move-object/from16 v1, p3

    const-string v2, "\\s+"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    const-string v3, "compile(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "input"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-static {v3}, LN2/o;->Q0(I)V

    invoke-virtual {v2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    const/16 v5, 0xa

    if-nez v4, :cond_0

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    move v6, v3

    :cond_1
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->start()I

    move-result v7

    invoke-virtual {v1, v6, v7}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->end()I

    move-result v6

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v7

    if-nez v7, :cond_1

    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v1, v6, v2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v1, v4

    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v0, Lr2/t;->d:Lr2/t;

    return-object v0

    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v4, v3

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    add-int/2addr v4, v6

    goto :goto_2

    :cond_5
    const/4 v1, 0x1

    if-ge v4, v1, :cond_6

    move v4, v1

    :cond_6
    sub-int v6, p2, v0

    invoke-static {v1, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    int-to-double v7, v0

    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v2, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move-wide v9, v7

    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v12, v3, 0x1

    if-ltz v3, :cond_8

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v13

    invoke-static {v1, v13}, Ljava/lang/Math;->max(II)I

    move-result v13

    int-to-double v13, v13

    move-object/from16 p3, v2

    int-to-double v1, v4

    div-double/2addr v13, v1

    int-to-double v1, v6

    mul-double/2addr v13, v1

    move v15, v4

    move-object/from16 p1, v5

    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    move-result-wide v4

    long-to-int v4, v4

    invoke-static/range {p3 .. p3}, Lr2/m;->t(Ljava/util/List;)I

    move-result v5

    if-ne v3, v5, :cond_7

    add-double/2addr v1, v7

    :goto_4
    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    move-result-wide v1

    long-to-int v1, v1

    goto :goto_5

    :cond_7
    add-double v1, v9, v13

    goto :goto_4

    :goto_5
    add-double/2addr v9, v13

    new-instance v2, Lcom/ar/music/app/data/LyricWordCue;

    add-int/lit8 v3, v4, 0x3c

    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-direct {v2, v4, v1, v11}, Lcom/ar/music/app/data/LyricWordCue;-><init>(IILjava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v5, p1

    move-object/from16 v2, p3

    move v3, v12

    move v4, v15

    const/4 v1, 0x1

    goto :goto_3

    :cond_8
    invoke-static {}, Lr2/m;->x()V

    const/4 v0, 0x0

    throw v0

    :cond_9
    return-object v0
.end method

.method private final finalizeCues(Lorg/json/JSONArray;I)Ljava/util/List;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            "I)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    const/4 v1, 0x1

    move/from16 v2, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    mul-int/lit16 v1, v1, 0x3e8

    invoke-virtual/range {p1 .. p1}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v3, v2}, LE1/b;->h0(II)LK2/d;

    move-result-object v2

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const-string v6, "startMs"

    if-eqz v5, :cond_1

    move-object v5, v2

    check-cast v5, LK2/c;

    invoke-virtual {v5}, LK2/c;->a()I

    move-result v5

    invoke-virtual {v0, v5}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {v5, v6, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    goto :goto_1

    :cond_0
    move v5, v3

    :goto_1
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual/range {p1 .. p1}, Lorg/json/JSONArray;->length()I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual/range {p1 .. p1}, Lorg/json/JSONArray;->length()I

    move-result v5

    move v7, v3

    :goto_2
    if-ge v7, v5, :cond_10

    invoke-virtual {v0, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    if-nez v8, :cond_2

    move-object/from16 v0, p0

    move/from16 v17, v1

    move-object/from16 v18, v4

    move/from16 v16, v5

    move-object/from16 v20, v6

    goto/16 :goto_b

    :cond_2
    if-ltz v7, :cond_3

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v9

    if-ge v7, v9, :cond_3

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    goto :goto_3

    :cond_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    :goto_3
    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    add-int/lit8 v10, v7, 0x1

    invoke-virtual/range {p1 .. p1}, Lorg/json/JSONArray;->length()I

    move-result v11

    if-ge v10, v11, :cond_4

    add-int/lit16 v11, v9, 0xc8

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    move-result v10

    invoke-static {v11, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_4

    :cond_4
    const/4 v10, 0x0

    :goto_4
    const-string v11, "endMs"

    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_5

    invoke-virtual {v8, v11, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v10

    goto :goto_5

    :cond_5
    if-eqz v10, :cond_6

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    goto :goto_5

    :cond_6
    add-int/lit16 v10, v9, 0x320

    if-le v1, v10, :cond_7

    move v10, v1

    goto :goto_5

    :cond_7
    add-int/lit16 v10, v9, 0x1068

    :goto_5
    if-gt v10, v9, :cond_8

    add-int/lit16 v10, v9, 0x960

    :cond_8
    const-string v13, "text"

    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "optString(...)"

    invoke-static {v15, v14}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v16, "\\s+"

    invoke-static/range {v16 .. v16}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    const-string v3, "compile(...)"

    invoke-static {v3, v12}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    const-string v12, " "

    invoke-virtual {v3, v12}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v12, "replaceAll(...)"

    invoke-static {v12, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v12, "words"

    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v8

    if-eqz v8, :cond_f

    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    move-result v12

    if-lez v12, :cond_f

    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    move-result v12

    const/4 v14, 0x0

    invoke-static {v14, v12}, LE1/b;->h0(II)LK2/d;

    move-result-object v12

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_e

    move-object/from16 v17, v12

    check-cast v17, LK2/c;

    invoke-virtual/range {v17 .. v17}, LK2/c;->a()I

    move-result v0

    move/from16 v17, v1

    invoke-virtual {v8, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_9

    move-object/from16 v18, v4

    move/from16 v16, v5

    :goto_7
    move-object/from16 v20, v6

    const/4 v4, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v18, v4

    move/from16 v16, v5

    const/4 v4, 0x0

    invoke-virtual {v1, v6, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v8, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v19

    if-eqz v19, :cond_a

    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v19

    if-nez v19, :cond_a

    invoke-virtual {v1, v11, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    goto :goto_8

    :cond_a
    if-eqz v0, :cond_b

    invoke-virtual {v0, v6, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    goto :goto_8

    :cond_b
    add-int/lit16 v0, v5, 0x1a4

    invoke-static {v10, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :goto_8
    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v19

    if-nez v19, :cond_c

    goto :goto_7

    :cond_c
    new-instance v4, Lcom/ar/music/app/data/LyricWordCue;

    move-object/from16 v20, v6

    add-int/lit8 v6, v5, 0x28

    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-direct {v4, v5, v0, v1}, Lcom/ar/music/app/data/LyricWordCue;-><init>(IILjava/lang/String;)V

    :goto_9
    if-eqz v4, :cond_d

    invoke-interface {v14, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_d
    move-object/from16 v0, p1

    move/from16 v5, v16

    move/from16 v1, v17

    move-object/from16 v4, v18

    move-object/from16 v6, v20

    goto/16 :goto_6

    :cond_e
    move/from16 v17, v1

    move-object/from16 v18, v4

    move/from16 v16, v5

    move-object/from16 v20, v6

    move-object/from16 v0, p0

    goto :goto_a

    :cond_f
    move/from16 v17, v1

    move-object/from16 v18, v4

    move/from16 v16, v5

    move-object/from16 v20, v6

    move-object/from16 v0, p0

    invoke-direct {v0, v9, v10, v3}, Lcom/ar/music/app/data/remote/ArApi;->estimateWords(IILjava/lang/String;)Ljava/util/List;

    move-result-object v14

    :goto_a
    new-instance v1, Lcom/ar/music/app/data/LyricCue;

    invoke-direct {v1, v9, v10, v3, v14}, Lcom/ar/music/app/data/LyricCue;-><init>(IILjava/lang/String;Ljava/util/List;)V

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_b
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v0, p1

    move/from16 v5, v16

    move/from16 v1, v17

    move-object/from16 v4, v18

    move-object/from16 v6, v20

    const/4 v3, 0x0

    goto/16 :goto_2

    :cond_10
    move-object/from16 v0, p0

    return-object v2
.end method

.method public static synthetic latest$default(Lcom/ar/music/app/data/remote/ArApi;ILu2/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/16 p1, 0xc

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi;->latest(ILu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final mapMusicError(Lcom/ar/music/app/data/remote/MusicException;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArApiException;
    .locals 3

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/MusicException;->getKind()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f7

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "Could not reach the music service. Check your connection and try again."

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "network"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_1
    const-string v0, "not_found"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 p2, 0x194

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string v1, "That page could not be found."

    invoke-direct {p1, v1, p2, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_2
    const-string v0, "offline"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_3
    const-string v0, "rate_limited"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    :goto_0
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 v0, 0x1f6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "unavailable"

    invoke-direct {p1, p2, v0, v1}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 p2, 0x1ad

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string v1, "The music service is rate-limiting requests right now. Try again shortly."

    invoke-direct {p1, v1, p2, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    :goto_1
    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x60e696c5 -> :sswitch_3
        -0x5c4df21d -> :sswitch_2
        0x604afb16 -> :sswitch_1
        0x6de15a2e -> :sswitch_0
    .end sparse-switch
.end method

.method private final mapStreamError(Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;
    .locals 3

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamFailure;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f7

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "not_found"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 v1, 0x194

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "That song could not be found."

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_1
    const-string v0, "not_playable"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 v1, 0x1a6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "This song cannot be streamed right now."

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_2
    const-string v0, "server"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 v0, 0x1f6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "unavailable"

    const-string v2, "This track is temporarily unavailable."

    invoke-direct {p1, v2, v0, v1}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_3
    const-string v0, "offline"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const-string v2, "Cannot reach the music service. Check your connection and try again."

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :sswitch_4
    const-string v0, "rate_limited"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    :cond_3
    :goto_0
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const-string v0, "network"

    const-string v2, "Could not reach the music service to resolve this song."

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    new-instance p1, Lcom/ar/music/app/data/remote/ArApiException;

    const/16 v1, 0x1ad

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "The music service is rate-limiting requests right now. Try again shortly."

    invoke-direct {p1, v2, v1, v0}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    :goto_1
    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x60e696c5 -> :sswitch_4
        -0x5c4df21d -> :sswitch_3
        -0x35fdd0bd -> :sswitch_2
        0x42c6a7a -> :sswitch_1
        0x604afb16 -> :sswitch_0
    .end sparse-switch
.end method

.method private final parseLyrics(Lcom/ar/music/app/data/Track;Lorg/json/JSONObject;)Lcom/ar/music/app/data/LyricsDoc;
    .locals 40

    move-object/from16 v0, p2

    const-string v1, "attribution"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const-string v3, "name"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_0

    move-object v10, v3

    goto :goto_0

    :cond_0
    move-object v10, v2

    :goto_0
    if-eqz v1, :cond_1

    const-string v3, "url"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1

    move-object v11, v1

    goto :goto_1

    :cond_1
    move-object v11, v2

    :goto_1
    const-string v1, "found"

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "reason"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lcom/ar/music/app/data/LyricsDoc;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    const-string v3, "metadata"

    invoke-static {v0, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v2, "This track needs a title and artist before lyrics can be found."

    :cond_2
    move-object v14, v2

    const/16 v15, 0x3f8

    const/16 v16, 0x0

    const-string v5, "not_found"

    const-string v6, "none"

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v16}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object v1

    :cond_3
    const-string v1, "instrumental"

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v0, Lcom/ar/music/app/data/LyricsDoc;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    const/16 v17, 0x5c0

    const/16 v18, 0x0

    const-string v7, "instrumental"

    const-string v8, "lrclib"

    const-string v9, "LRCLIB"

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x1

    const/16 v16, 0x0

    move-object v5, v0

    invoke-direct/range {v5 .. v18}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object v0

    :cond_4
    const-string v1, "lines"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    sget-object v4, Lr2/t;->d:Lr2/t;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v5

    if-lez v5, :cond_5

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v5

    move-object/from16 v6, p0

    invoke-direct {v6, v1, v5}, Lcom/ar/music/app/data/remote/ArApi;->finalizeCues(Lorg/json/JSONArray;I)Ljava/util/List;

    move-result-object v1

    move-object/from16 v19, v1

    goto :goto_2

    :cond_5
    move-object/from16 v6, p0

    move-object/from16 v19, v4

    :goto_2
    const-string v1, "synced"

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    const-string v5, "https://lrclib.net"

    const-string v7, "LRCLIB"

    if-eqz v1, :cond_d

    invoke-interface/range {v19 .. v19}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_d

    const-string v1, "hasWordSync"

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    if-eqz v19, :cond_6

    invoke-interface/range {v19 .. v19}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-interface/range {v19 .. v19}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/LyricCue;

    invoke-virtual {v1}, Lcom/ar/music/app/data/LyricCue;->getWords()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_3

    :cond_8
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/LyricWordCue;

    invoke-virtual {v4}, Lcom/ar/music/app/data/LyricWordCue;->getStartMs()I

    move-result v4

    if-ltz v4, :cond_9

    invoke-virtual {v1}, Lcom/ar/music/app/data/LyricCue;->getWords()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-le v1, v2, :cond_7

    move/from16 v21, v2

    goto :goto_5

    :cond_a
    :goto_4
    move/from16 v21, v3

    :goto_5
    new-instance v0, Lcom/ar/music/app/data/LyricsDoc;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v13

    if-nez v10, :cond_b

    move-object/from16 v17, v7

    goto :goto_6

    :cond_b
    move-object/from16 v17, v10

    :goto_6
    if-nez v11, :cond_c

    move-object/from16 v18, v5

    goto :goto_7

    :cond_c
    move-object/from16 v18, v11

    :goto_7
    const/16 v24, 0x680

    const/16 v25, 0x0

    const-string v14, "synced"

    const-string v15, "lrclib"

    const-string v16, "LRCLIB"

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object v12, v0

    invoke-direct/range {v12 .. v25}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object v0

    :cond_d
    const-string v1, "plain"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v1

    invoke-static {v3, v1}, LE1/b;->h0(II)LK2/d;

    move-result-object v1

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_e
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    move-object v3, v1

    check-cast v3, LK2/c;

    invoke-virtual {v3}, LK2/c;->a()I

    move-result v3

    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_f

    goto :goto_9

    :cond_f
    move-object v3, v2

    :goto_9
    if-eqz v3, :cond_e

    invoke-interface {v4, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_10
    move-object/from16 v20, v4

    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    new-instance v0, Lcom/ar/music/app/data/LyricsDoc;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v13

    if-nez v10, :cond_11

    move-object/from16 v17, v7

    goto :goto_a

    :cond_11
    move-object/from16 v17, v10

    :goto_a
    if-nez v11, :cond_12

    move-object/from16 v18, v5

    goto :goto_b

    :cond_12
    move-object/from16 v18, v11

    :goto_b
    const/16 v24, 0x740

    const/16 v25, 0x0

    const-string v14, "plain"

    const-string v15, "lrclib"

    const-string v16, "LRCLIB"

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object v12, v0

    invoke-direct/range {v12 .. v25}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object v0

    :cond_13
    new-instance v0, Lcom/ar/music/app/data/LyricsDoc;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v27

    const/16 v38, 0x7f8

    const/16 v39, 0x0

    const-string v28, "not_found"

    const-string v29, "none"

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    move-object/from16 v26, v0

    invoke-direct/range {v26 .. v39}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object v0
.end method

.method private final qualityLabel(Lcom/ar/music/app/data/remote/ResolvedStream;)Ljava/lang/String;
    .locals 4

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getCodec()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toLowerCase(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "opus"

    const/4 v3, 0x0

    invoke-static {v0, v3, v2}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v0, "Opus"

    goto :goto_0

    :cond_1
    const-string v2, "aac"

    invoke-static {v0, v3, v2}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v0, "AAC"

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_3

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toUpperCase(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    const-string v0, "Audio"

    :goto_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getBitrateKbps()Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "High quality ("

    if-eqz p1, :cond_4

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " kbps)"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_4
    const-string p1, ")"

    invoke-static {v1, v0, p1}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public static synthetic radio$default(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILjava/util/List;Lu2/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/16 p2, 0x10

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    sget-object p3, Lr2/t;->d:Lr2/t;

    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/ArApi;->radio(Ljava/lang/String;ILjava/util/List;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic recommendations$default(Lcom/ar/music/app/data/remote/ArApi;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_0

    const/16 p4, 0xe

    :cond_0
    move v4, p4

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/ar/music/app/data/remote/ArApi;->recommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic search$default(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILu2/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/16 p2, 0x18

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/ArApi;->search(Ljava/lang/String;ILu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final toTrack(Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;)Lcom/ar/music/app/data/Track;
    .locals 21

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getArtists()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v0, "Unknown artist"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getArtistLine()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v6, ", "

    const/4 v7, 0x0

    const/16 v10, 0x3e

    move-object v5, v0

    invoke-static/range {v5 .. v10}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v1

    :cond_4
    move-object v12, v1

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getAlbumTitle()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_5

    const-string v1, "Single"

    :cond_5
    move-object v2, v1

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getMood()Ljava/lang/String;

    move-result-object v1

    const/4 v11, 0x0

    if-eqz v1, :cond_7

    invoke-static {v1}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_6

    goto :goto_2

    :cond_6
    move-object v1, v11

    :goto_2
    if-nez v1, :cond_9

    :cond_7
    if-eqz p2, :cond_8

    invoke-static/range {p2 .. p2}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    move-object/from16 v1, p2

    goto :goto_3

    :cond_8
    move-object v1, v11

    :cond_9
    :goto_3
    if-nez v1, :cond_a

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v6, " "

    const/4 v7, 0x0

    const/16 v10, 0x3e

    move-object v5, v0

    invoke-static/range {v5 .. v10}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/MoodsKt;->detectMoodId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_a
    move-object/from16 v19, v1

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->hash36(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v5, 0x24

    invoke-static {v5}, Lp3/d;->q(I)V

    invoke-static {v1, v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v6

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    int-to-long v8, v1

    rem-long/2addr v6, v8

    long-to-int v1, v6

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, ":art"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/ar/music/app/data/ModelsKt;->hash36(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5}, Lp3/d;->q(I)V

    invoke-static {v6, v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v5

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getART_STYLES()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    int-to-long v7, v7

    rem-long/2addr v5, v7

    long-to-int v5, v5

    const-string v6, "ytm-"

    invoke-static {v6, v3}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getDurationSec()I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getArtworkUrl()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_b

    invoke-static {v7}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_b

    move-object v9, v7

    goto :goto_4

    :cond_b
    move-object v9, v11

    :goto_4
    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getPlays()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_c

    invoke-static {v7}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_c

    move-object v10, v7

    goto :goto_5

    :cond_c
    move-object v10, v11

    :goto_5
    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/remote/RawTrack;->getExplicit()Z

    move-result v11

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Palette;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object v14

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getART_STYLES()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v15, v1

    check-cast v15, Ljava/lang/String;

    new-instance v20, Lcom/ar/music/app/data/Track;

    move-object/from16 v1, v20

    const/16 v17, 0x4000

    const/16 v18, 0x0

    const-string v13, "aether"

    const/16 v16, 0x0

    move-object v7, v2

    move-object v2, v6

    move-object v5, v0

    move-object v6, v12

    move-object/from16 v12, v19

    invoke-direct/range {v1 .. v18}, Lcom/ar/music/app/data/Track;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILE2/g;)V

    return-object v20
.end method

.method public static synthetic trending$default(Lcom/ar/music/app/data/remote/ArApi;ILu2/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/16 p1, 0xc

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi;->trending(ILu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final audioUrl(Lcom/ar/music/app/data/Track;)Ljava/lang/String;
    .locals 1

    const-string v0, "track"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object p1

    const-string v0, "ytm-"

    invoke-static {p1, v0}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "armusic://stream/"

    invoke-static {v0, p1}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final downloadToFile(Lcom/ar/music/app/data/Track;Ljava/io/File;LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Track;",
            "Ljava/io/File;",
            "LD2/c;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v7, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;

    const/4 v6, 0x0

    move-object v1, v7

    move-object v2, p1

    move-object v3, p2

    move-object v4, p0

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;-><init>(Lcom/ar/music/app/data/Track;Ljava/io/File;Lcom/ar/music/app/data/remote/ArApi;LD2/c;Lu2/d;)V

    invoke-static {v0, v7, p4}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final health(Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$health$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/ar/music/app/data/remote/ArApi$health$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Lu2/d;)V

    invoke-static {v0, v1, p1}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final latest(ILu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$latest$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/remote/ArApi$latest$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;ILu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final lyrics(Lcom/ar/music/app/data/Track;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Track;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/Track;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final radio(Ljava/lang/String;ILjava/util/List;Lu2/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p3, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "ytm-"

    invoke-static {v1, v2}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    const/16 v0, 0x5a

    invoke-static {v0, p3}, Lr2/l;->V(ILjava/util/ArrayList;)Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    sget-object p3, LQ2/F;->a:LX2/e;

    sget-object p3, LX2/d;->f:LX2/d;

    new-instance v6, Lcom/ar/music/app/data/remote/ArApi$radio$2;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/remote/ArApi$radio$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILjava/util/List;Lu2/d;)V

    invoke-static {p3, v6, p4}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final recommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p3, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "ytm-"

    invoke-static {v1, v2}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    const/16 v0, 0x3c

    invoke-static {v0, p3}, Lr2/l;->V(ILjava/util/ArrayList;)Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    sget-object p3, LQ2/F;->a:LX2/e;

    sget-object p3, LX2/d;->f:LX2/d;

    new-instance v7, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;

    const/4 v6, 0x0

    move-object v0, v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)V

    invoke-static {p3, v7, p5}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final search(Ljava/lang/String;ILu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1

    :cond_0
    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$search$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, Lcom/ar/music/app/data/remote/ArApi$search$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILu2/d;)V

    invoke-static {v0, v1, p3}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final suggest(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x2

    if-ge v0, v1, :cond_0

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1

    :cond_0
    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$suggest$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/remote/ArApi$suggest$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final trending(ILu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/remote/ArApi$trending$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/remote/ArApi$trending$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;ILu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
