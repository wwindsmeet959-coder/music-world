.class public final synthetic LV1/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p6, p0, LV1/L;->d:I

    iput-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/L;->h:Ljava/lang/Object;

    iput-object p3, p0, LV1/L;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/L;->f:Ljava/lang/Object;

    iput p5, p0, LV1/L;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV1/L;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    iput-object p2, p0, LV1/L;->e:Ljava/lang/Object;

    iput-object p3, p0, LV1/L;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/L;->i:Ljava/lang/Object;

    iput p5, p0, LV1/L;->g:I

    return-void
.end method

.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;I)V
    .locals 1

    .line 3
    const/4 v0, 0x4

    iput v0, p0, LV1/L;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    iput-object p2, p0, LV1/L;->e:Ljava/lang/Object;

    iput-object p3, p0, LV1/L;->h:Ljava/lang/Object;

    iput-object p4, p0, LV1/L;->f:Ljava/lang/Object;

    iput p5, p0, LV1/L;->g:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;I)V
    .locals 1

    .line 4
    const/4 v0, 0x0

    iput v0, p0, LV1/L;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/L;->i:Ljava/lang/Object;

    iput-object p3, p0, LV1/L;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/L;->h:Ljava/lang/Object;

    iput p5, p0, LV1/L;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/L;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/L;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Li0/f;

    iget-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    iget-object p1, p0, LV1/L;->f:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LR/a;

    iget-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    invoke-static/range {v1 .. v6}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/L;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Track;

    iget-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV1/S2;

    iget-object p1, p0, LV1/L;->f:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LV/q;

    iget-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LV1/j4;

    invoke-static/range {v0 .. v5}, Lm0/d;->b(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/L;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Track;

    iget-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LV1/j4;

    iget-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV1/S2;

    iget-object p1, p0, LV1/L;->f:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/util/List;

    invoke-static/range {v0 .. v5}, LV1/B1;->f(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/util/List;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/L;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Track;

    iget-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    iget-object p1, p0, LV1/L;->f:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV/q;

    iget-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LD2/a;

    invoke-static/range {v0 .. v5}, LE1/b;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/L;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object p1, p0, LV1/L;->f:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LV/q;

    iget-object p1, p0, LV1/L;->h:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    iget-object p1, p0, LV1/L;->e:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Ljava/lang/String;

    iget-object p1, p0, LV1/L;->i:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lcom/ar/music/app/data/Palette;

    invoke-static/range {v0 .. v5}, Lm0/d;->e(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
