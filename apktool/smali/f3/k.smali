.class public final Lf3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ld3/s;

.field public b:Z


# direct methods
.method public constructor <init>(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 10

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld3/s;

    new-instance v9, Lf3/j;

    const-class v4, Lf3/k;

    const-string v5, "readIfAbsent"

    const/4 v2, 0x2

    const-string v6, "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z"

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v1, v9

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, Lf3/j;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {v0, p1, v9}, Ld3/s;-><init>(Lkotlinx/serialization/descriptors/SerialDescriptor;Lf3/j;)V

    iput-object v0, p0, Lf3/k;->a:Ld3/s;

    return-void
.end method
