.class public final synthetic LV1/G0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:J

.field public final synthetic g:LV1/j4;

.field public final synthetic h:LV1/S2;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/util/List;JLV1/j4;LV1/S2;II)V
    .locals 0

    iput p8, p0, LV1/G0;->d:I

    iput-object p1, p0, LV1/G0;->j:Ljava/lang/Object;

    iput-object p2, p0, LV1/G0;->e:Ljava/util/List;

    iput-wide p3, p0, LV1/G0;->f:J

    iput-object p5, p0, LV1/G0;->g:LV1/j4;

    iput-object p6, p0, LV1/G0;->h:LV1/S2;

    iput p7, p0, LV1/G0;->i:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/G0;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/G0;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object p1, p0, LV1/G0;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lcom/ar/music/app/data/UserPlaylist;

    iget-object v2, p0, LV1/G0;->e:Ljava/util/List;

    iget-wide v3, p0, LV1/G0;->f:J

    iget-object v5, p0, LV1/G0;->g:LV1/j4;

    iget-object v6, p0, LV1/G0;->h:LV1/S2;

    invoke-static/range {v1 .. v8}, Lp3/l;->j(Lcom/ar/music/app/data/UserPlaylist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/G0;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LV1/G0;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Artist;

    iget-object v1, p0, LV1/G0;->e:Ljava/util/List;

    iget-wide v2, p0, LV1/G0;->f:J

    iget-object v4, p0, LV1/G0;->g:LV1/j4;

    iget-object v5, p0, LV1/G0;->h:LV1/S2;

    invoke-static/range {v0 .. v7}, Lp3/l;->b(Lcom/ar/music/app/data/Artist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/G0;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LV1/G0;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Album;

    iget-object v1, p0, LV1/G0;->e:Ljava/util/List;

    iget-wide v2, p0, LV1/G0;->f:J

    iget-object v4, p0, LV1/G0;->g:LV1/j4;

    iget-object v5, p0, LV1/G0;->h:LV1/S2;

    invoke-static/range {v0 .. v7}, Lp3/l;->a(Lcom/ar/music/app/data/Album;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
