.class public final Lt/O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lt/O;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LD2/c;

.field public final d:LD2/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lt/O;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v1, v2, v2}, Lt/O;-><init>(IILD2/c;LD2/c;)V

    sput-object v0, Lt/O;->e:Lt/O;

    return-void
.end method

.method public constructor <init>(IILD2/c;LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lt/O;->a:I

    iput p2, p0, Lt/O;->b:I

    iput-object p3, p0, Lt/O;->c:LD2/c;

    iput-object p4, p0, Lt/O;->d:LD2/c;

    return-void
.end method
