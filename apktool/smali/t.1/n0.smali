.class public final Lt/n0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:Lt/n0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt/n0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lt/n0;->e:Lt/n0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    new-instance v0, Lt/C;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0
.end method
