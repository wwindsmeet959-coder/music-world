.class public final Ll1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ll1/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ll1/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ll1/i;->a:Ll1/i;

    return-void
.end method


# virtual methods
.method public final a(Lu3/D;)Ll1/b;
    .locals 6

    new-instance v0, Lu3/g;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lu3/g;-><init>(Lu3/j;I)V

    :try_start_0
    invoke-static {v0}, Lk1/e;->q(Ljava/io/InputStream;)Lk1/e;

    move-result-object p1
    :try_end_0
    .catch Landroidx/datastore/preferences/protobuf/y; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x0

    new-array v1, v0, [Ll1/f;

    new-instance v2, Ll1/b;

    invoke-direct {v2, v0}, Ll1/b;-><init>(Z)V

    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ll1/f;

    const-string v3, "pairs"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ll1/b;->b()V

    array-length v3, v1

    const/4 v4, 0x0

    if-gtz v3, :cond_3

    invoke-virtual {p1}, Lk1/e;->o()Ljava/util/Map;

    move-result-object p1

    const-string v0, "preferencesProto.preferencesMap"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk1/i;

    const-string v3, "name"

    invoke-static {v3, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "value"

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk1/i;->E()I

    move-result v3

    if-nez v3, :cond_0

    const/4 v3, -0x1

    goto :goto_1

    :cond_0
    sget-object v5, Ll1/h;->a:[I

    invoke-static {v3}, Lo/j;->b(I)I

    move-result v3

    aget v3, v5, v3

    :goto_1
    packed-switch v3, :pswitch_data_0

    :pswitch_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :pswitch_1
    new-instance p1, Lh1/b;

    const-string v0, "Value not set."

    invoke-direct {p1, v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :pswitch_2
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->w()Landroidx/datastore/preferences/protobuf/g;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/g;->size()I

    move-result v1

    if-nez v1, :cond_1

    sget-object v0, Landroidx/datastore/preferences/protobuf/w;->b:[B

    goto :goto_2

    :cond_1
    new-array v5, v1, [B

    invoke-virtual {v0, v1, v5}, Landroidx/datastore/preferences/protobuf/g;->i(I[B)V

    move-object v0, v5

    :goto_2
    const-string v1, "value.bytes.toByteArray()"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_3
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->D()Lk1/g;

    move-result-object v0

    invoke-virtual {v0}, Lk1/g;->p()Landroidx/datastore/preferences/protobuf/v;

    move-result-object v0

    const-string v1, "value.stringSet.stringsList"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_4
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->C()Ljava/lang/String;

    move-result-object v0

    const-string v1, "value.string"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_5
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_6
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->A()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_7
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->y()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_8
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->z()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_9
    new-instance v3, Ll1/e;

    invoke-direct {v3, v1}, Ll1/e;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lk1/i;->v()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->e(Ll1/e;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_a
    new-instance p1, Lh1/b;

    const-string v0, "Value case is null."

    invoke-direct {p1, v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_2
    new-instance p1, Ll1/b;

    invoke-virtual {v2}, Ll1/b;->a()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1}, Ll1/b;-><init>(Ljava/util/Map;Z)V

    return-object p1

    :cond_3
    aget-object p1, v1, v0

    throw v4

    :catch_0
    move-exception p1

    new-instance v0, Lh1/b;

    const-string v1, "Unable to parse preferences proto."

    invoke-direct {v0, v1, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;Lu3/C;)V
    .locals 6

    check-cast p1, Ll1/b;

    invoke-virtual {p1}, Ll1/b;->a()Ljava/util/Map;

    move-result-object p1

    invoke-static {}, Lk1/e;->p()Lk1/c;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll1/e;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, v2, Ll1/e;->a:Ljava/lang/String;

    instance-of v3, v1, Ljava/lang/Boolean;

    if-eqz v3, :cond_0

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v4, Lk1/i;

    invoke-static {v4, v1}, Lk1/i;->s(Lk1/i;Z)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto/16 :goto_1

    :cond_0
    instance-of v3, v1, Ljava/lang/Float;

    if-eqz v3, :cond_1

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v4, Lk1/i;

    invoke-static {v4, v1}, Lk1/i;->t(Lk1/i;F)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto/16 :goto_1

    :cond_1
    instance-of v3, v1, Ljava/lang/Double;

    if-eqz v3, :cond_2

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v4

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v1, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v1, Lk1/i;

    invoke-static {v1, v4, v5}, Lk1/i;->q(Lk1/i;D)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto/16 :goto_1

    :cond_2
    instance-of v3, v1, Ljava/lang/Integer;

    if-eqz v3, :cond_3

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v4, Lk1/i;

    invoke-static {v4, v1}, Lk1/i;->u(Lk1/i;I)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto/16 :goto_1

    :cond_3
    instance-of v3, v1, Ljava/lang/Long;

    if-eqz v3, :cond_4

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v1, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v1, Lk1/i;

    invoke-static {v1, v4, v5}, Lk1/i;->n(Lk1/i;J)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto :goto_1

    :cond_4
    instance-of v3, v1, Ljava/lang/String;

    if-eqz v3, :cond_5

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v4, Lk1/i;

    invoke-static {v4, v1}, Lk1/i;->o(Lk1/i;Ljava/lang/String;)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto :goto_1

    :cond_5
    instance-of v3, v1, Ljava/util/Set;

    if-eqz v3, :cond_6

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    invoke-static {}, Lk1/g;->q()Lk1/f;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"

    invoke-static {v5, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Ljava/util/Set;

    check-cast v1, Ljava/lang/Iterable;

    invoke-virtual {v4}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v5, v4, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v5, Lk1/g;

    invoke-static {v5, v1}, Lk1/g;->n(Lk1/g;Ljava/lang/Iterable;)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v1, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v1, Lk1/i;

    invoke-virtual {v4}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v4

    check-cast v4, Lk1/g;

    invoke-static {v1, v4}, Lk1/i;->p(Lk1/i;Lk1/g;)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    goto :goto_1

    :cond_6
    instance-of v3, v1, [B

    if-eqz v3, :cond_7

    invoke-static {}, Lk1/i;->F()Lk1/h;

    move-result-object v3

    check-cast v1, [B

    sget-object v4, Landroidx/datastore/preferences/protobuf/g;->f:Landroidx/datastore/preferences/protobuf/g;

    array-length v4, v1

    const/4 v5, 0x0

    invoke-static {v1, v5, v4}, Landroidx/datastore/preferences/protobuf/g;->h([BII)Landroidx/datastore/preferences/protobuf/g;

    move-result-object v1

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v4, v3, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v4, Lk1/i;

    invoke-static {v4, v1}, Lk1/i;->r(Lk1/i;Landroidx/datastore/preferences/protobuf/g;)V

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object v1

    check-cast v1, Lk1/i;

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/s;->c()V

    iget-object v3, v0, Landroidx/datastore/preferences/protobuf/s;->e:Landroidx/datastore/preferences/protobuf/u;

    check-cast v3, Lk1/e;

    invoke-static {v3}, Lk1/e;->n(Lk1/e;)Landroidx/datastore/preferences/protobuf/J;

    move-result-object v3

    invoke-virtual {v3, v2, v1}, Landroidx/datastore/preferences/protobuf/J;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "PreferencesSerializer does not support type: "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/u;

    move-result-object p1

    check-cast p1, Lk1/e;

    new-instance v0, Lu3/B;

    invoke-direct {v0, p2}, Lu3/B;-><init>(Lu3/C;)V

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/u;->a(Landroidx/datastore/preferences/protobuf/Y;)I

    move-result p2

    sget-object v1, Landroidx/datastore/preferences/protobuf/k;->h:Ljava/util/logging/Logger;

    const/16 v1, 0x1000

    if-le p2, v1, :cond_9

    move p2, v1

    :cond_9
    new-instance v1, Landroidx/datastore/preferences/protobuf/k;

    invoke-direct {v1, v0, p2}, Landroidx/datastore/preferences/protobuf/k;-><init>(Ljava/io/OutputStream;I)V

    invoke-virtual {p1, v1}, Landroidx/datastore/preferences/protobuf/u;->b(Landroidx/datastore/preferences/protobuf/k;)V

    iget p1, v1, Landroidx/datastore/preferences/protobuf/k;->f:I

    if-lez p1, :cond_a

    invoke-virtual {v1}, Landroidx/datastore/preferences/protobuf/k;->I()V

    :cond_a
    return-void
.end method
