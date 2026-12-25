.class public final LV1/Z1;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/g;


# instance fields
.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:I

.field public final synthetic g:D

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:LD2/c;


# direct methods
.method public constructor <init>(Ljava/util/List;IDLjava/lang/String;ZZLD2/c;)V
    .locals 0

    iput-object p1, p0, LV1/Z1;->e:Ljava/util/List;

    iput p2, p0, LV1/Z1;->f:I

    iput-wide p3, p0, LV1/Z1;->g:D

    iput-object p5, p0, LV1/Z1;->h:Ljava/lang/String;

    iput-boolean p6, p0, LV1/Z1;->i:Z

    iput-boolean p7, p0, LV1/Z1;->j:Z

    iput-object p8, p0, LV1/Z1;->k:LD2/c;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Lu/c;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result v1

    check-cast p3, LJ/p;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p4, p2, 0x6

    if-nez p4, :cond_1

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    :goto_0
    or-int/2addr p1, p2

    goto :goto_1

    :cond_1
    move p1, p2

    :goto_1
    and-int/lit8 p2, p2, 0x30

    if-nez p2, :cond_3

    invoke-virtual {p3, v1}, LJ/p;->e(I)Z

    move-result p2

    if-eqz p2, :cond_2

    const/16 p2, 0x20

    goto :goto_2

    :cond_2
    const/16 p2, 0x10

    :goto_2
    or-int/2addr p1, p2

    :cond_3
    and-int/lit16 p2, p1, 0x93

    const/16 p4, 0x92

    if-ne p2, p4, :cond_5

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_4

    :cond_5
    :goto_3
    iget-object p2, p0, LV1/Z1;->e:Ljava/util/List;

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/LyricCue;

    const p2, 0x4afe84cb    # 8340069.5f

    invoke-virtual {p3, p2}, LJ/p;->V(I)V

    const p2, 0x3c39e99f

    invoke-virtual {p3, p2}, LJ/p;->V(I)V

    iget-object p2, p0, LV1/Z1;->k:LD2/c;

    invoke-virtual {p3, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p4

    invoke-virtual {p3, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr p4, v2

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p4, :cond_6

    sget-object p4, LJ/l;->a:LJ/W;

    if-ne v2, p4, :cond_7

    :cond_6
    new-instance v2, LV1/Y1;

    invoke-direct {v2, p2, v0}, LV1/Y1;-><init>(LD2/c;Lcom/ar/music/app/data/LyricCue;)V

    invoke-virtual {p3, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    move-object v8, v2

    check-cast v8, LD2/a;

    const/4 p2, 0x0

    invoke-virtual {p3, p2}, LJ/p;->q(Z)V

    sget p4, Lcom/ar/music/app/data/LyricCue;->$stable:I

    and-int/lit8 p1, p1, 0x70

    or-int v10, p4, p1

    iget-wide v3, p0, LV1/Z1;->g:D

    iget-object v5, p0, LV1/Z1;->h:Ljava/lang/String;

    iget v2, p0, LV1/Z1;->f:I

    iget-boolean v6, p0, LV1/Z1;->i:Z

    iget-boolean v7, p0, LV1/Z1;->j:Z

    move-object v9, p3

    invoke-static/range {v0 .. v10}, La/a;->G(Lcom/ar/music/app/data/LyricCue;IIDLjava/lang/String;ZZLD2/a;LJ/p;I)V

    invoke-virtual {p3, p2}, LJ/p;->q(Z)V

    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
