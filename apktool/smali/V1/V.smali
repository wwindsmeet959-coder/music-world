.class public final synthetic LV1/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LV/q;

.field public final synthetic h:F

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LV1/j4;LV1/S2;LV/q;FII)V
    .locals 0

    iput p7, p0, LV1/V;->d:I

    iput-object p1, p0, LV1/V;->j:Ljava/lang/Object;

    iput-object p2, p0, LV1/V;->e:LV1/j4;

    iput-object p3, p0, LV1/V;->f:LV1/S2;

    iput-object p4, p0, LV1/V;->g:LV/q;

    iput p5, p0, LV1/V;->h:F

    iput p6, p0, LV1/V;->i:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LV1/V;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/V;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v4, p0, LV1/V;->g:LV/q;

    iget v5, p0, LV1/V;->h:F

    iget-object p1, p0, LV1/V;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lcom/ar/music/app/data/UserPlaylist;

    iget-object v2, p0, LV1/V;->e:LV1/j4;

    iget-object v3, p0, LV1/V;->f:LV1/S2;

    invoke-static/range {v1 .. v7}, Lp3/d;->i(Lcom/ar/music/app/data/UserPlaylist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/V;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v3, p0, LV1/V;->g:LV/q;

    iget v4, p0, LV1/V;->h:F

    iget-object p1, p0, LV1/V;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Artist;

    iget-object v1, p0, LV1/V;->e:LV1/j4;

    iget-object v2, p0, LV1/V;->f:LV1/S2;

    invoke-static/range {v0 .. v6}, Lp3/d;->b(Lcom/ar/music/app/data/Artist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/V;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v3, p0, LV1/V;->g:LV/q;

    iget v4, p0, LV1/V;->h:F

    iget-object p1, p0, LV1/V;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Album;

    iget-object v1, p0, LV1/V;->e:LV1/j4;

    iget-object v2, p0, LV1/V;->f:LV1/S2;

    invoke-static/range {v0 .. v6}, Lp3/d;->a(Lcom/ar/music/app/data/Album;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
