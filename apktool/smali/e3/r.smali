.class public final Le3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Le3/r;

.field public static final b:Le3/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le3/r;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Le3/r;->a:Le3/r;

    sget-object v0, Le3/q;->b:Le3/q;

    sput-object v0, Le3/r;->b:Le3/q;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lr2/x;->e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;

    new-instance v0, Lkotlinx/serialization/json/c;

    sget-object v1, Ld3/a0;->a:Ld3/a0;

    sget-object v1, Le3/j;->a:Le3/j;

    sget-object v1, Ld3/a0;->a:Ld3/a0;

    sget-object v2, Le3/j;->a:Le3/j;

    new-instance v3, Ld3/D;

    invoke-direct {v3, v1, v2}, Ld3/D;-><init>(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V

    invoke-virtual {v3, p1}, Ld3/a;->e(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-direct {v0, p1}, Lkotlinx/serialization/json/c;-><init>(Ljava/util/Map;)V

    return-object v0
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Le3/r;->b:Le3/q;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, Lkotlinx/serialization/json/c;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/x;->c(Lkotlinx/serialization/encoding/Encoder;)V

    sget-object v0, Ld3/a0;->a:Ld3/a0;

    sget-object v0, Le3/j;->a:Le3/j;

    sget-object v0, Ld3/a0;->a:Ld3/a0;

    sget-object v1, Le3/j;->a:Le3/j;

    new-instance v2, Ld3/D;

    invoke-direct {v2, v0, v1}, Ld3/D;-><init>(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V

    invoke-virtual {v2, p1, p2}, Ld3/D;->serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V

    return-void
.end method
