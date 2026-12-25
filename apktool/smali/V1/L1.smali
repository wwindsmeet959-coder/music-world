.class public final synthetic LV1/L1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZI)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LV1/L1;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L1;->h:Ljava/lang/Object;

    iput-object p2, p0, LV1/L1;->i:Ljava/lang/Object;

    iput-object p3, p0, LV1/L1;->e:Ljava/lang/String;

    iput-object p4, p0, LV1/L1;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/L1;->k:Ljava/lang/Object;

    iput-boolean p6, p0, LV1/L1;->f:Z

    iput p7, p0, LV1/L1;->g:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLD2/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV1/L1;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L1;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/L1;->h:Ljava/lang/Object;

    iput-object p3, p0, LV1/L1;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/L1;->j:Ljava/lang/Object;

    iput-boolean p5, p0, LV1/L1;->f:Z

    iput-object p6, p0, LV1/L1;->k:Ljava/lang/Object;

    iput p7, p0, LV1/L1;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/L1;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/L1;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object v1, p0, LV1/L1;->e:Ljava/lang/String;

    iget-object p1, p0, LV1/L1;->h:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    iget-object p1, p0, LV1/L1;->i:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    iget-object p1, p0, LV1/L1;->j:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Ljava/lang/String;

    iget-boolean v5, p0, LV1/L1;->f:Z

    iget-object p1, p0, LV1/L1;->k:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LD2/a;

    invoke-static/range {v1 .. v8}, LV1/g4;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/L1;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LV1/L1;->h:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/ar/music/app/data/Track;

    iget-object p1, p0, LV1/L1;->k:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LV1/S2;

    iget-boolean v5, p0, LV1/L1;->f:Z

    iget-object p1, p0, LV1/L1;->i:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lcom/ar/music/app/data/LyricsDoc;

    iget-object v2, p0, LV1/L1;->e:Ljava/lang/String;

    iget-object p1, p0, LV1/L1;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LV1/j4;

    invoke-static/range {v0 .. v7}, La/a;->K(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
