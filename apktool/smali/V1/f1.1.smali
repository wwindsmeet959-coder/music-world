.class public final LV1/f1;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/g;


# instance fields
.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;


# direct methods
.method public constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;)V
    .locals 0

    iput-object p1, p0, LV1/f1;->e:Ljava/util/List;

    iput-object p2, p0, LV1/f1;->f:LV1/j4;

    iput-object p3, p0, LV1/f1;->g:LV1/S2;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu/c;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, LJ/p;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    :goto_0
    or-int/2addr p1, p4

    goto :goto_1

    :cond_1
    move p1, p4

    :goto_1
    and-int/lit8 p4, p4, 0x30

    if-nez p4, :cond_3

    invoke-virtual {p3, p2}, LJ/p;->e(I)Z

    move-result p4

    if-eqz p4, :cond_2

    const/16 p4, 0x20

    goto :goto_2

    :cond_2
    const/16 p4, 0x10

    :goto_2
    or-int/2addr p1, p4

    :cond_3
    and-int/lit16 p1, p1, 0x93

    const/16 p4, 0x92

    if-ne p1, p4, :cond_5

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_4

    :cond_5
    :goto_3
    iget-object p1, p0, LV1/f1;->e:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/Track;

    const p2, -0x713551b4

    invoke-virtual {p3, p2}, LJ/p;->V(I)V

    sget p2, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 p2, p2, 0x240

    iget-object p4, p0, LV1/f1;->f:LV1/j4;

    iget-object v0, p0, LV1/f1;->g:LV1/S2;

    invoke-static {p1, p4, v0, p3, p2}, LE1/b;->k(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LJ/p;->q(Z)V

    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
