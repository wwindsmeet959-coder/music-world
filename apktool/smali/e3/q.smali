.class public final Le3/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/descriptors/SerialDescriptor;


# static fields
.field public static final b:Le3/q;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:Ld3/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le3/q;

    invoke-direct {v0}, Le3/q;-><init>()V

    sput-object v0, Le3/q;->b:Le3/q;

    const-string v0, "kotlinx.serialization.json.JsonObject"

    sput-object v0, Le3/q;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ld3/a0;->a:Ld3/a0;

    sget-object v0, Le3/j;->a:Le3/j;

    sget-object v0, Ld3/a0;->a:Ld3/a0;

    sget-object v1, Le3/j;->a:Le3/j;

    new-instance v2, Ld3/C;

    invoke-interface {v0}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    invoke-interface {v1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v1

    const-string v3, "keyDesc"

    invoke-static {v3, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "valueDesc"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "kotlin.collections.LinkedHashMap"

    invoke-direct {v2, v3, v0, v1}, Ld3/C;-><init>(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    iput-object v2, p0, Le3/q;->a:Ld3/C;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)I
    .locals 1

    const-string v0, "name"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0, p1}, Ld3/C;->a(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    sget-object v0, Le3/q;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final c()Lp3/d;
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lb3/h;->l:Lb3/h;

    return-object v0
.end method

.method public final d()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lr2/t;->d:Lr2/t;

    return-object v0
.end method

.method public final e()I
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x2

    return v0
.end method

.method public final f(I)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final j(I)Ljava/util/List;
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0, p1}, Ld3/C;->j(I)Ljava/util/List;

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1
.end method

.method public final k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0, p1}, Ld3/C;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    return-object p1
.end method

.method public final l(I)Z
    .locals 1

    iget-object v0, p0, Le3/q;->a:Ld3/C;

    invoke-virtual {v0, p1}, Ld3/C;->l(I)Z

    const/4 p1, 0x0

    return p1
.end method
