.class public final Ld3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Ld3/f;

.field public static final b:Ld3/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld3/f;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld3/f;->a:Ld3/f;

    new-instance v0, Ld3/T;

    sget-object v1, Lb3/d;->j:Lb3/d;

    const-string v2, "kotlin.Boolean"

    invoke-direct {v0, v2, v1}, Ld3/T;-><init>(Ljava/lang/String;Lb3/e;)V

    sput-object v0, Ld3/f;->b:Ld3/T;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->g()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Ld3/f;->b:Ld3/T;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->h(Z)V

    return-void
.end method
