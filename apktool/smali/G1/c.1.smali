.class public final synthetic LG1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LG1/c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v0, p0

    iget v1, v0, LG1/c;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ljava/util/Map$Entry;

    const-string v2, "<destruct>"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlinx/serialization/json/b;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v3, v2}, Lf3/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    const/16 v2, 0x3a

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lb3/a;

    const-string v2, "$this$buildSerialDescriptor"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, LF1/e;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, LF1/e;-><init>(I)V

    new-instance v3, Le3/k;

    invoke-direct {v3, v2}, Le3/k;-><init>(LD2/a;)V

    const-string v2, "JsonPrimitive"

    invoke-static {v1, v2, v3}, Lb3/a;->a(Lb3/a;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v2, LF1/e;

    const/16 v3, 0xb

    invoke-direct {v2, v3}, LF1/e;-><init>(I)V

    new-instance v3, Le3/k;

    invoke-direct {v3, v2}, Le3/k;-><init>(LD2/a;)V

    const-string v2, "JsonNull"

    invoke-static {v1, v2, v3}, Lb3/a;->a(Lb3/a;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v2, LF1/e;

    const/16 v3, 0xc

    invoke-direct {v2, v3}, LF1/e;-><init>(I)V

    new-instance v3, Le3/k;

    invoke-direct {v3, v2}, Le3/k;-><init>(LD2/a;)V

    const-string v2, "JsonLiteral"

    invoke-static {v1, v2, v3}, Lb3/a;->a(Lb3/a;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v2, LF1/e;

    const/16 v3, 0xd

    invoke-direct {v2, v3}, LF1/e;-><init>(I)V

    new-instance v3, Le3/k;

    invoke-direct {v3, v2}, Le3/k;-><init>(LD2/a;)V

    const-string v2, "JsonObject"

    invoke-static {v1, v2, v3}, Lb3/a;->a(Lb3/a;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v2, LF1/e;

    const/16 v3, 0xe

    invoke-direct {v2, v3}, LF1/e;-><init>(I)V

    new-instance v3, Le3/k;

    invoke-direct {v3, v2}, Le3/k;-><init>(LD2/a;)V

    const-string v2, "JsonArray"

    invoke-static {v1, v2, v3}, Lb3/a;->a(Lb3/a;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lb3/a;

    const-string v2, "<this>"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Track;

    const-string v2, "it"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_5
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v1, "it"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v1

    xor-int/lit8 v22, v1, 0x1

    const v26, 0x77ffff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v1

    return-object v1

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Throwable;

    const-string v2, "it"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Throwable;

    const-string v2, "it"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    return-object v1

    :pswitch_8
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/LibrarySnapshot;

    const-string v1, "it"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v7, Lr2/t;->d:Lr2/t;

    const/16 v8, 0xf

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v9}, Lcom/ar/music/app/data/LibrarySnapshot;->copy$default(Lcom/ar/music/app/data/LibrarySnapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v1

    return-object v1

    :pswitch_9
    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Settings;

    const-string v2, "s"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Lcom/ar/music/app/data/Settings;

    move-object v3, v2

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v13

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v22

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v23

    const v27, 0x73fdff

    const/16 v28, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-direct/range {v3 .. v28}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V

    return-object v2

    :pswitch_a
    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Settings;

    const-string v2, "it"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v53, 0x7ffe03

    const/16 v54, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const v32, 0x3f1eb852    # 0.62f

    const v33, 0x3ec28f5c    # 0.38f

    const v34, 0x3f19999a    # 0.6f

    const v35, 0x3f1eb852    # 0.62f

    const v36, 0x3f147ae1    # 0.58f

    const/high16 v37, 0x3f800000    # 1.0f

    const v38, 0x3f333333    # 0.7f

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    move-object/from16 v29, v1

    invoke-static/range {v29 .. v54}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v1

    return-object v1

    :pswitch_b
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    return-object v1

    :pswitch_c
    move-object/from16 v1, p1

    check-cast v1, LJ/J;

    const-string v2, "$this$DisposableEffect"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, LV1/G;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LV1/G;-><init>(I)V

    return-object v1

    :pswitch_d
    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Track;

    const-string v2, "it"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_e
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_f
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_10
    move-object/from16 v1, p1

    check-cast v1, Lu2/g;

    instance-of v2, v1, LQ2/s;

    if-eqz v2, :cond_0

    check-cast v1, LQ2/s;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return-object v1

    :pswitch_11
    move-object/from16 v1, p1

    check-cast v1, LG1/i;

    return-object v1

    :pswitch_12
    move-object/from16 v1, p1

    check-cast v1, Ls0/P;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
