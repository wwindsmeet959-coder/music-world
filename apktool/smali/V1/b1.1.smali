.class public final LV1/b1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/g;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LV1/S2;


# direct methods
.method public constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/b1;->d:Ljava/util/List;

    iput-object p2, p0, LV1/b1;->e:LV1/j4;

    iput-object p3, p0, LV1/b1;->f:LV1/S2;

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Lu/c;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    move-object v9, p3

    check-cast v9, LJ/p;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string p4, "$this$items"

    invoke-static {p4, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x30

    if-nez p1, :cond_1

    invoke-virtual {v9, p2}, LJ/p;->e(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const/16 p1, 0x20

    goto :goto_0

    :cond_0
    const/16 p1, 0x10

    :goto_0
    or-int/2addr p3, p1

    :cond_1
    and-int/lit16 p1, p3, 0x91

    const/16 p3, 0x90

    if-ne p1, p3, :cond_3

    invoke-virtual {v9}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v9}, LJ/p;->Q()V

    goto :goto_7

    :cond_3
    :goto_1
    iget-object p1, p0, LV1/b1;->d:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Track;

    new-instance v1, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p1, p3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {v1, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/ar/music/app/data/Track;

    invoke-virtual {p3}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    add-int/lit8 p1, p2, 0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    if-nez p2, :cond_5

    const-string p1, "TOP"

    :goto_3
    move-object v6, p1

    goto :goto_4

    :cond_5
    const/4 p1, 0x0

    goto :goto_3

    :goto_4
    invoke-static {v9}, LV1/C0;->w(LJ/p;)Z

    move-result p1

    if-eqz p1, :cond_6

    const/16 p1, 0xa8

    :goto_5
    int-to-float p1, p1

    move v8, p1

    goto :goto_6

    :cond_6
    const/16 p1, 0xc4

    goto :goto_5

    :goto_6
    sget p1, Lcom/ar/music/app/data/Track;->$stable:I

    const p2, 0xc01200

    or-int v10, p1, p2

    iget-object v2, p0, LV1/b1;->e:LV1/j4;

    iget-object v3, p0, LV1/b1;->f:LV1/S2;

    const/4 v4, 0x0

    const/4 v7, 0x1

    invoke-static/range {v0 .. v10}, Lp3/d;->o(Lcom/ar/music/app/data/Track;Ljava/util/ArrayList;LV1/j4;LV1/S2;LV/q;Ljava/lang/Integer;Ljava/lang/String;ZFLJ/p;I)V

    :goto_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
