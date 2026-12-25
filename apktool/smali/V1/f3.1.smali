.class public final synthetic LV1/f3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Ljava/io/Serializable;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LV1/f3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/f3;->i:Ljava/io/Serializable;

    iput-object p2, p0, LV1/f3;->j:Ljava/lang/Object;

    iput-boolean p3, p0, LV1/f3;->e:Z

    iput-boolean p4, p0, LV1/f3;->f:Z

    iput-object p5, p0, LV1/f3;->k:Ljava/lang/Object;

    iput p6, p0, LV1/f3;->g:I

    iput p7, p0, LV1/f3;->h:I

    return-void
.end method

.method public synthetic constructor <init>(ZZ[FLcom/ar/music/app/data/Palette;LV/q;II)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LV1/f3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/f3;->e:Z

    iput-boolean p2, p0, LV1/f3;->f:Z

    iput-object p3, p0, LV1/f3;->i:Ljava/io/Serializable;

    iput-object p4, p0, LV1/f3;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/f3;->k:Ljava/lang/Object;

    iput p6, p0, LV1/f3;->g:I

    iput p7, p0, LV1/f3;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/f3;->d:I

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p1, p0, LV1/f3;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LV1/f3;->i:Ljava/io/Serializable;

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    iget-object p1, p0, LV1/f3;->j:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    iget-object p1, p0, LV1/f3;->k:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LD2/c;

    iget v8, p0, LV1/f3;->h:I

    iget-boolean v3, p0, LV1/f3;->e:Z

    iget-boolean v4, p0, LV1/f3;->f:Z

    invoke-static/range {v1 .. v8}, Lp3/l;->k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p1, p0, LV1/f3;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object p1, p0, LV1/f3;->k:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LV/q;

    iget v5, p0, LV1/f3;->g:I

    iget-boolean v0, p0, LV1/f3;->e:Z

    iget-boolean v1, p0, LV1/f3;->f:Z

    iget-object p1, p0, LV1/f3;->i:Ljava/io/Serializable;

    move-object v2, p1

    check-cast v2, [F

    iget-object p1, p0, LV1/f3;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lcom/ar/music/app/data/Palette;

    invoke-static/range {v0 .. v7}, Lm0/d;->l(ZZ[FLcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
