.class public final enum LP1/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum f:LP1/b;

.field public static final enum g:LP1/b;

.field public static final synthetic h:[LP1/b;


# instance fields
.field public final d:Z

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LP1/b;

    const-string v1, "ENABLED"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3, v3}, LP1/b;-><init>(Ljava/lang/String;IZZ)V

    sput-object v0, LP1/b;->f:LP1/b;

    new-instance v1, LP1/b;

    const-string v4, "READ_ONLY"

    invoke-direct {v1, v4, v3, v3, v2}, LP1/b;-><init>(Ljava/lang/String;IZZ)V

    new-instance v4, LP1/b;

    const-string v5, "WRITE_ONLY"

    const/4 v6, 0x2

    invoke-direct {v4, v5, v6, v2, v3}, LP1/b;-><init>(Ljava/lang/String;IZZ)V

    new-instance v3, LP1/b;

    const-string v5, "DISABLED"

    const/4 v6, 0x3

    invoke-direct {v3, v5, v6, v2, v2}, LP1/b;-><init>(Ljava/lang/String;IZZ)V

    sput-object v3, LP1/b;->g:LP1/b;

    filled-new-array {v0, v1, v4, v3}, [LP1/b;

    move-result-object v0

    sput-object v0, LP1/b;->h:[LP1/b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZZ)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-boolean p3, p0, LP1/b;->d:Z

    iput-boolean p4, p0, LP1/b;->e:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LP1/b;
    .locals 1

    const-class v0, LP1/b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LP1/b;

    return-object p0
.end method

.method public static values()[LP1/b;
    .locals 1

    sget-object v0, LP1/b;->h:[LP1/b;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LP1/b;

    return-object v0
.end method
