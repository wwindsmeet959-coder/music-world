.class public final Le3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/descriptors/SerialDescriptor;


# static fields
.field public static final b:Le3/d;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:Ld3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le3/d;

    invoke-direct {v0}, Le3/d;-><init>()V

    sput-object v0, Le3/d;->b:Le3/d;

    const-string v0, "kotlinx.serialization.json.JsonArray"

    sput-object v0, Le3/d;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Le3/j;->a:Le3/j;

    new-instance v1, Ld3/b;

    invoke-interface {v0}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    const-string v2, "elementDesc"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v1, v0}, Ld3/E;-><init>(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    iput-object v1, p0, Le3/d;->a:Ld3/b;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)I
    .locals 1

    const-string v0, "name"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0, p1}, Ld3/E;->a(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    sget-object v0, Le3/d;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final c()Lp3/d;
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lb3/h;->k:Lb3/h;

    return-object v0
.end method

.method public final d()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lr2/t;->d:Lr2/t;

    return-object v0
.end method

.method public final e()I
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    return v0
.end method

.method public final f(I)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final j(I)Ljava/util/List;
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0, p1}, Ld3/E;->j(I)Ljava/util/List;

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1
.end method

.method public final k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0, p1}, Ld3/E;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    return-object p1
.end method

.method public final l(I)Z
    .locals 1

    iget-object v0, p0, Le3/d;->a:Ld3/b;

    invoke-virtual {v0, p1}, Ld3/E;->l(I)Z

    const/4 p1, 0x0

    return p1
.end method
