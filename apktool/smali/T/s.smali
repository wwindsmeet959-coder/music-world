.class public final LT/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/util/Collection;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LT/s;->e:I

    .line 1
    iput p1, p0, LT/s;->f:I

    iput-object p2, p0, LT/s;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p3, p0, LT/s;->e:I

    iput-object p1, p0, LT/s;->g:Ljava/lang/Object;

    iput p2, p0, LT/s;->f:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LT/s;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lv/C;

    iget-object v0, p0, LT/s;->g:Ljava/lang/Object;

    check-cast v0, Lu/w;

    iget-object v0, v0, Lu/w;->a:Lu/a;

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LT/i;->f()LD2/c;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v1}, LT/u;->d(LT/i;)LT/i;

    move-result-object v3

    invoke-static {v1, v3, v2}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    const/4 v1, 0x0

    :goto_1
    iget v2, v0, Lu/a;->a:I

    if-ge v1, v2, :cond_2

    iget v2, p0, LT/s;->f:I

    add-int v5, v2, v1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-wide v6, Lv/F;->a:J

    iget-object v2, p1, Lv/C;->b:Lv/E;

    iget-object v4, v2, Lv/E;->c:LI0/h;

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    iget-object v9, p1, Lv/C;->a:Ljava/util/ArrayList;

    new-instance v10, Lv/P;

    iget-object v8, v2, Lv/E;->b:Lv/Q;

    move-object v3, v10

    invoke-direct/range {v3 .. v8}, Lv/P;-><init>(LI0/h;IJLv/Q;)V

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, La0/t;

    iget v0, p0, LT/s;->f:I

    invoke-static {p1, v0}, La0/d;->C(La0/t;I)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v0, p0, LT/s;->g:Ljava/lang/Object;

    check-cast v0, LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_3

    :cond_3
    const/4 p1, 0x0

    :goto_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/util/List;

    iget v0, p0, LT/s;->f:I

    iget-object v1, p0, LT/s;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {p1, v0, v1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
