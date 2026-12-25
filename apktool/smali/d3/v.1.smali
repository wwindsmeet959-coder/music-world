.class public final Ld3/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Ld3/v;

.field public static final b:Ld3/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld3/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld3/v;->a:Ld3/v;

    new-instance v0, Ld3/T;

    sget-object v1, Lb3/d;->n:Lb3/d;

    const-string v2, "kotlin.Float"

    invoke-direct {v0, v2, v1}, Ld3/T;-><init>(Ljava/lang/String;Lb3/e;)V

    sput-object v0, Ld3/v;->b:Ld3/T;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->A()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Ld3/v;->b:Ld3/T;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->l(F)V

    return-void
.end method
