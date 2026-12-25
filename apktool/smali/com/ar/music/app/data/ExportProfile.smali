.class public final Lcom/ar/music/app/data/ExportProfile;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/ExportProfile$$serializer;,
        Lcom/ar/music/app/data/ExportProfile$Companion;
    }
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/ar/music/app/data/ExportProfile$Companion;


# instance fields
.field private final name:Ljava/lang/String;

.field private final plan:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/data/ExportProfile$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/ExportProfile$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/ExportProfile;->Companion:Lcom/ar/music/app/data/ExportProfile$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;ILE2/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ld3/W;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    if-nez p4, :cond_0

    .line 3
    const-string p2, "Alex Mercer"

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    .line 5
    const-string p1, "Glass Member"

    .line 6
    iput-object p1, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    goto :goto_0

    :cond_1
    iput-object p3, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "name"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "plan"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ILE2/g;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 8
    const-string p1, "Alex Mercer"

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const-string p2, "Glass Member"

    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ExportProfile;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/ExportProfile;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ExportProfile;->copy(Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/ExportProfile;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/ExportProfile;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 3

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    const-string v1, "Alex Mercer"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    const-string v1, "Glass Member"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :goto_1
    iget-object p0, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    check-cast p1, Lf3/r;

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0, p0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_3
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/ExportProfile;
    .locals 1

    const-string v0, "name"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "plan"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/ExportProfile;

    invoke-direct {v0, p1, p2}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ExportProfile;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ExportProfile;

    iget-object v1, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getPlan()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/ExportProfile;->name:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/ExportProfile;->plan:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ExportProfile(name="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", plan="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
