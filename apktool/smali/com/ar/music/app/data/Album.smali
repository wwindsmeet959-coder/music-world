.class public final Lcom/ar/music/app/data/Album;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final artStyle:Ljava/lang/String;

.field private final artistId:Ljava/lang/String;

.field private final artistName:Ljava/lang/String;

.field private final artworkUrl:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final paletteKey:Ljava/lang/String;

.field private final title:Ljava/lang/String;

.field private final trackIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistId"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistName"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "trackIds"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    invoke-static {v0, p7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    iput-object p4, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    iput-object p5, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    iput-object p6, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    iput-object p7, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    iput-object p8, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/Album;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/Album;
    .locals 9

    move-object v0, p0

    move/from16 v1, p9

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    goto :goto_4

    :cond_4
    move-object v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v1, v1, 0x80

    if-eqz v1, :cond_7

    iget-object v1, v0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v1, p8

    :goto_7
    move-object p1, v2

    move-object p2, v3

    move-object p3, v4

    move-object p4, v5

    move-object p5, v6

    move-object p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v1

    invoke-virtual/range {p0 .. p8}, Lcom/ar/music/app/data/Album;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/Album;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final component8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/Album;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/ar/music/app/data/Album;"
        }
    .end annotation

    const-string v0, "id"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistId"

    move-object v4, p3

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistName"

    move-object v5, p4

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "trackIds"

    move-object v6, p5

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    move-object/from16 v7, p6

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    move-object/from16 v8, p7

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/Album;

    move-object v1, v0

    move-object/from16 v9, p8

    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/Album;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/Album;

    iget-object v1, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final getArtStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaletteKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final getTrackIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    iget-object v0, p0, Lcom/ar/music/app/data/Album;->id:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/Album;->title:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/Album;->artistId:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/Album;->artistName:Ljava/lang/String;

    iget-object v4, p0, Lcom/ar/music/app/data/Album;->trackIds:Ljava/util/List;

    iget-object v5, p0, Lcom/ar/music/app/data/Album;->paletteKey:Ljava/lang/String;

    iget-object v6, p0, Lcom/ar/music/app/data/Album;->artStyle:Ljava/lang/String;

    iget-object v7, p0, Lcom/ar/music/app/data/Album;->artworkUrl:Ljava/lang/String;

    const-string v8, "Album(id="

    const-string v9, ", title="

    const-string v10, ", artistId="

    invoke-static {v8, v0, v9, v1, v10}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", artistName="

    const-string v8, ", trackIds="

    invoke-static {v0, v2, v1, v3, v8}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", paletteKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", artStyle="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", artworkUrl="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
